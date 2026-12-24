public class LoanService {
    private LoanStore store = new LoanStore();
    private FineCalculator fineCalculator;
    private LoanNotifier notifier = new LoanNotifier();

    public LoanService(FineCalculator fineCalculator) {
        this.fineCalculator = fineCalculator;
    }

    public void issueBook(Borrowable book, Member member) {
        if (book == null) {
            System.out.println("Invalid book: null");
            return;
        }
        if (!book.isAvailable()) {
            System.out.println(((Book) book).getTitle() + " is not available");
            return;
        }

        book.borrow();
        Loan loan = new Loan((Book) book, member);
        store.add(loan);
        notifier.notifyBorrowed(loan);
    }

    public void returnBook(Borrowable book, int daysLate) {
        if (book == null) {
            System.out.println("Invalid book: null");
            return;
        }

        Loan loan = store.findByBook((Book) book);
        if (loan == null) {
            System.out.println("No loan found for " + ((Book) book).getTitle());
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