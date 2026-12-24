// Only reason to change: the report layout
public class LoanReport {
    public void print(LoanStore store) {
        System.out.println("----- Active Loans: " + store.getAll().size() + " -----");
        for (Loan loan : store.getAll()) {
            System.out.println(loan.getBook().getTitle() + " -> " + loan.getMember().getName());
        }
    }
}
