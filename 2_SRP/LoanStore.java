import java.util.ArrayList;
import java.util.List;

// Only reason to change: how loans are stored
public class LoanStore {
    private MySQLDatabase database = new MySQLDatabase(); // left for Member 5 (DIP)
    private List<Loan> loans = new ArrayList<>();

    public void add(Loan loan) {
        loans.add(loan);
        database.save("Loan of " + loan.getBook().getTitle()
                + " to " + loan.getMember().getName());
    }

    public Loan findByBook(Book book) {
        for (Loan loan : loans) {
            if (loan.getBook() == book) {
                return loan;
            }
        }
        return null;
    }

    public void remove(Loan loan, double fine) {
        loans.remove(loan);
        database.save("Return of " + loan.getBook().getTitle() + ", fine Rs. " + fine);
    }

    public List<Loan> getAll() {
        return loans;
    }
}
