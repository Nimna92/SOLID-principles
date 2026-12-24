public class Librarian implements BookSearcher, BookManager {

    private String name;

    public Librarian(String name) {
        this.name = name;
    }

    @Override
    public void searchBook(String title) {
        System.out.println(name + " is searching for " + title);
    }

    @Override
    public void addBook(Book book) {
        System.out.println(name + " added book: " + book.getTitle());
    }

    @Override
    public void removeBook(Book book) {
        System.out.println(name + " removed book: " + book.getTitle());
    }
}