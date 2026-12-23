# Library Management System

## Run the project on Windows

Run the launcher from a PowerShell terminal in this project folder.

```powershell
.\run.cmd
```

The launcher looks for a JDK in `JAVA_HOME`, on `PATH`, in the standard Android Studio installation, and in the VS Code Red Hat Java extension. It uses the compiler and runtime from the same JDK, writes class files to `build`, and runs `Main` with `build` as its classpath. The source uses Java 8 APIs. The Windows launcher was verified with the JDK bundled with Android Studio.

### Why the original commands failed

| Symptom | Cause and fix |
|---|---|
| `javac` or `java` is not recognized | PowerShell could not find Java on `PATH` in the project environment. Use `run.cmd` or add the JDK's `bin` directory to the current terminal as shown below. A JDK supplies both the compiler and runtime. |
| `file not found` during compilation | Open the terminal in the folder containing `Main.java` and the other eight `.java` files. Enter each command on its own line. A backslash before or after `*.java` changes the file path passed to the compiler. |
| `Could not find or load main class Main` | After a successful build with `-d build`, run `java -cp build Main` to point Java to `Main.class`. |

To run the compiler and runtime manually, use these PowerShell commands. The JDK path below is installed on this workstation. On a different computer, set `JAVA_HOME` to the folder containing `bin\javac.exe` and `bin\java.exe`.

```powershell
Set-Location -LiteralPath 'C:\xampp\htdocs\LibraryManager\SOLID principles'
$env:JAVA_HOME = 'C:\Program Files\Android\Android Studio\jbr'
$env:Path = "$env:JAVA_HOME\bin;$env:Path"
javac -version
java -version
$sources = (Get-ChildItem -File -Filter '*.java').FullName
javac -encoding UTF-8 -d build $sources
if ($LASTEXITCODE -eq 0) { java -cp build Main }
```

The `JAVA_HOME` and `PATH` assignments apply to the current terminal session. The launcher works without setting them on this workstation.

## 1. Initial System Design (Before SOLID)

### 1.1 Problem description and business domain

The library needs to track individual book copies, register members, issue and return loans, calculate overdue fines, and notify borrowers. A librarian performs registration, checkout, return, and reporting through `LibraryOperations`. `Main` acts as that client in the console demonstration. Regular members can borrow available copies. Guests can be registered, and a guest checkout attempt is rejected.

The baseline models one library in one process. Books, members, and loan history are stored in memory for the duration of the run. Notifications are printed to the console. `Main` supplies fixed dates, a 14-day loan period, and a daily fine of `10.00` as demonstration settings. The assignment brief leaves those values to the implementation.

| Rule | Effect on the workflow |
|---|---|
| A book ID identifies one physical copy. ISBN identifies an edition. | Copies of the same edition can share an ISBN when their copy IDs differ. Duplicate book IDs and duplicate member IDs are rejected. |
| A checkout requires a registered book and member. | An accepted checkout records one loan and marks the copy unavailable. An unavailable copy or a guest checkout is rejected before a new loan is recorded. |
| A return requires an existing open loan and a date on or after issue. | A valid return records the date and fine, closes the loan, and makes the copy available. Returning a closed loan again is rejected. |
| Overdue days begin the day after the due date. | At return, the fine equals `max(0, days between due date and return date) × daily fine`. `BigDecimal` preserves decimal amounts. |
| Successful issue and return operations produce notifications. | `LibraryManager` creates a notification for the member's email address and passes it to the console sender after updating the loan and copy. |

### 1.2 Initial class diagram

![Before-SOLID class diagram of the Library Management System](InitialSystemDesign.png)

The [PlantUML source](InitialSystemDesign.puml) is editable. Each `Loan` links one physical `Book` to one `Member`. Either can appear in multiple historical loans. `LibraryManager` keeps those loans and owns the concrete notification sender. `GuestMember` inherits the borrowing method from `Member` and overrides its behavior.

### 1.3 Initial Java source code and workflow

| Source file | Responsibility and relationships |
|---|---|
| [Main.java](Main.java) | Creates the sample `Book`, `Member`, and `GuestMember`, uses `LibraryOperations` to run the demonstration, and reads the returned `Loan`. |
| [LibraryOperations.java](LibraryOperations.java) | Exposes book registration, member registration, checkout, return, and reporting to clients. |
| [LibraryManager.java](LibraryManager.java) | Implements `LibraryOperations`, stores the entities, owns the due-date and fine rules, and creates notifications for its concrete sender. |
| [Book.java](Book.java) | Stores copy ID, bibliographic data, and availability. `Member` marks it borrowed and `LibraryManager` restores availability after a successful return. |
| [Member.java](Member.java) | Stores identity and contact details and defines the borrowing behavior used by the manager. |
| [GuestMember.java](GuestMember.java) | Is registered as a `Member` and rejects the inherited borrowing operation. |
| [Loan.java](Loan.java) | Holds the book, borrower, issue date, due date, optional return date, and recorded fine. It validates the return before updating the date and fine together. |
| [Notification.java](Notification.java) | Holds the notification ID, address, message, channel, and timestamp. |
| [EmailNotificationSender.java](EmailNotificationSender.java) | Displays the `Notification` supplied by `LibraryManager`. |

On checkout, `LibraryManager.issueLoan` looks up the book and member, calculates the due date, and calls `Member.borrowBook`. A regular member marks the copy unavailable, and the manager records the loan. If the guest override throws or the copy is already unavailable, execution stops before the manager stores the loan or sends a notification.

On return, `LibraryManager.returnBook` finds the loan and calculates the fine. `Loan.recordReturn` validates the return and sets its date and fine. The manager then makes the copy available and sends the return notification. A rejected return leaves the loan and copy in their previous states.

### 1.4 Design flaw identification

The initial code demonstrates the five design problems that the assignment asks the group to address in later refactoring stages.

| Principle | Evidence in the initial code | Impact |
|---|---|---|
| **Single Responsibility** | `LibraryManager` owns catalog storage, member registration, lending, fine calculation, notification creation and dispatch, and reporting. | Changes to several independent library concerns can require editing and retesting the same class. |
| **Open/Closed** | `LibraryManager.calculateFine` implements a single per-day formula. The rate is configurable. | A different rule, such as a grace period, requires changing the manager's source code. |
| **Liskov Substitution** | A regular `Member.borrowBook` accepts an available copy. `GuestMember.borrowBook` throws `UnsupportedOperationException` for that same valid base-class input. | A client working with a `Member` has to handle the guest-specific failure despite using the base type. `Main` demonstrates the failure. |
| **Interface Segregation** | `Main.printEndOfDayReport` calls only `printReport`, through `LibraryOperations`. | This reporting client depends on a contract that also exposes catalog, registration, and loan operations. |
| **Dependency Inversion** | `LibraryManager` creates an `EmailNotificationSender` and calls it directly. | Changing the delivery mechanism or supplying a test sender requires changing the manager. |

### 1.5 Demonstration results

| Scenario in `Main` | Observed result |
|---|---|
| Guest requests the available copy. | Checkout is rejected and the regular member can then borrow the same copy. |
| Regular member checks out on 1 December 2026 and returns on 18 December 2026. | The due date is 15 December 2026. Three overdue days produce a fine of `30.00`. The copy becomes available. |
| The same copy is reissued on 19 December 2026 and returned on 2 January 2027. | The return is on the due date and the fine is `0.00`. |
| The librarian prints the report. | It lists the available copy, both registered members, and both closed loans. Four notifications were printed during the successful operations. |
