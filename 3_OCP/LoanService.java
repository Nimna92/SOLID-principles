// Only reason to change: the steps for issuing and returning a book
public class LoanService {
    private LoanStore store = new LoanStore();
    private FineCalculator fineCalculator;
    private LoanNotifier notifier = new LoanNotifier();

    public LoanService(FineCalculator fineCalculator) {
        this.fineCalculator = fineCalculator;
    }

    public void issueBook(Book book, Member member) {
        if (!book.isAvailable()) {
            System.out.println(book.getTitle() + " is not available");
            return;
        }
        book.borrow();
        Loan loan = new Loan(book, member);
        store.add(loan);
        notifier.notifyBorrowed(loan);
    }

    public void returnBook(Book book, int daysLate) {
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

    public LoanStore getStore() {
        return store;
    }
}
