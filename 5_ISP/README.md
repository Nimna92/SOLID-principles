
# 5 - Interface Segregation Principle (ISP)

## 1. Introduction

The Interface Segregation Principle is the fourth principle of SOLID.
It states that clients should not be forced to depend on methods
that they do not use.

## 2. Problem in the Previous Design

In the previous design, the LibraryUser interface contained
four methods:

- searchBook()
- payFine()
- addBook()
- removeBook()

Both Member and Librarian were forced to implement all these methods.

However, members do not manage library books, and librarians
do not pay fines.

As a result, unnecessary methods were implemented. Empty methods
and UnsupportedOperationException were used.

## 3. Refactoring Solution

The large LibraryUser interface was divided into three smaller
interfaces.

### BookSearcher
Provides the searchBook() operation.

### FinePayer
Provides the payFine() operation.

### BookManager
Provides addBook() and removeBook() operations.

## 4. Updated Class Responsibilities

- Member implements BookSearcher and FinePayer.
- Librarian implements BookSearcher and BookManager.

Each class now implements only the operations it requires.

## 5. Benefits

- Removes unnecessary methods.
- Improves code organization.
- Reduces unwanted dependencies.
- Makes the system easier to maintain.
- Improves flexibility and reusability.

## 6. Testing

The Java program was compiled and executed successfully.

Command:

    javac -d out *.java
    java -cp out Main

The ISP demonstration successfully tested book searching,
fine payment (through a FinePayer reference), and librarian book
management.

## 7. Conclusion

The Interface Segregation Principle was applied by replacing
the large LibraryUser interface with smaller, specific interfaces.

This improved the design by ensuring that each class depends
only on the operations it actually needs.
