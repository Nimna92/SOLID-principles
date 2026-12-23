import java.util.ArrayList;
import java.util.List;

// SRP VIOLATION: loans, fines, database, notifications and reports in one class.
public class LibraryManager {

    // DIP VIOLATION: high-level class creates concrete low-level classes
    private MySQLDatabase database = new MySQLDatabase();
    private EmailSender emailSender = new EmailSender();

    private List<Loan> loans = new ArrayList<>();

    public void issueBook(Book book, Member member) {
        if (!book.isAvailable()) {
            System.out.println(book.getTitle() + " is not available");
            return;
        }
        book.borrow();
        loans.add(new Loan(book, member));
        database.save("Loan of " + book.getTitle() + " to " + member.getName());
        emailSender.sendEmail(new Notification(member.getEmail(),
                "You borrowed " + book.getTitle()));
    }

    public void returnBook(Book book, int daysLate) {
        Loan found = null;
        for (Loan loan : loans) {
            if (loan.getBook() == book) {
                found = loan;
            }
        }
        if (found == null) {
            System.out.println("No loan found for " + book.getTitle());
            return;
        }
        book.giveBack();
        loans.remove(found);

        Member member = found.getMember();
        double fine = calculateFine(member, daysLate);
        database.save("Return of " + book.getTitle() + ", fine Rs. " + fine);
        emailSender.sendEmail(new Notification(member.getEmail(),
                "You returned " + book.getTitle() + ". Fine: Rs. " + fine));
    }

    // OCP VIOLATION: every new member type means editing this method
    public double calculateFine(Member member, int daysLate) {
        if (member.getType().equals("STUDENT")) {
            return daysLate * 10.0;
        } else if (member.getType().equals("STAFF")) {
            return daysLate * 5.0;
        }
        return 0;
    }

    public void printReport() {
        System.out.println("----- Active Loans: " + loans.size() + " -----");
        for (Loan loan : loans) {
            System.out.println(loan.getBook().getTitle() + " -> " + loan.getMember().getName());
        }
    }
}
