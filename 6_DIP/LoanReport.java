import java.util.List;

// Only reason to change: the report layout
public class LoanReport {
    public void print(List<Loan> loans) {
        System.out.println("----- Active Loans: " + loans.size() + " -----");
        for (Loan loan : loans) {
            System.out.println(loan.getBook().getTitle() + " -> " + loan.getMember().getName());
        }
    }
}
