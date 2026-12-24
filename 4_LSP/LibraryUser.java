// ISP VIOLATION: one fat interface for students, staff and librarians.
public interface LibraryUser {
    void searchBook(String title);
    void payFine(double amount);
    void addBook(Book book);
    void removeBook(Book book);
}
