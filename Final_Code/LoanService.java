public class LoanService {
    private final LoanRepository store;
    private final FineAssessment fineCalculator;
    private final LoanNotifications notifier;

    public LoanService(LoanRepository store, FineAssessment fineCalculator, LoanNotifications notifier) {
        this.store = store;
        this.fineCalculator = fineCalculator;
        this.notifier = notifier;
    }

    public void issueBook(LoanableBook book, Member member) {
        if (!book.isAvailable()) {
            System.out.println(book.getTitle() + " is not available");
            return;
        }
        book.borrow();
        Loan loan = new Loan(book, member);
        store.add(loan);
        notifier.notifyBorrowed(loan);
    }

    public void returnBook(LoanableBook book, int daysLate) {
        Loan loan = store.findByBook(book);
        if (loan == null) {
            System.out.println("No loan found for " + book.getTitle());
            return;
        }
        book.giveBack();
        double fine = fineCalculator.calculateFine(loan.getMember(), daysLate);
        store.remove(loan, fine);
        notifier.notifyReturned(loan, fine);
    }
}
