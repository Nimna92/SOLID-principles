public interface LoanRepository {
    void add(Loan loan);
    Loan findByBook(Book book);
    void remove(Loan loan, double fine);
}
