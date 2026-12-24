public interface LoanNotifications {
    void notifyBorrowed(Loan loan);
    void notifyReturned(Loan loan, double fine);
}
