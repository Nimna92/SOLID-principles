import java.util.ArrayList;
import java.util.List;

// Only reason to change: how loans are stored
public class LoanStore implements LoanRepository {
    private final RecordWriter records;
    private final List<Loan> loans = new ArrayList<>();

    public LoanStore(RecordWriter records) {
        this.records = records;
    }

    public void add(Loan loan) {
        loans.add(loan);
        records.save("Loan of " + loan.getBook().getTitle()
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
        records.save("Return of " + loan.getBook().getTitle() + ", fine Rs. " + fine);
    }

    public List<Loan> getAll() {
        return List.copyOf(loans);
    }
}
