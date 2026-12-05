/**
 * Book entity (initial design).
 * Plain data holder plus availability toggling.
 */

public class Book{

    private int bookId;
    private String title;
    private String author;
    private String isbn;
    private boolean isAvailable;

    public Book(int bookID, String title, String author, String isbn){
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.isAvailable = true;
    }

    public int getBookID() {return bookId; }
    public String getTitle() {return title; }
    public String getAuthor() {return author; }
    public String getIsbn() {return isbn; }
    public boolean isAvailable() { return isAvailable; }

    public void markAsBorrowed() { 
        this.isAvailable = false; 
    
    }

    public void markAsReturned() {
        this.isAvailable = true; 
    }

    @Override
    public String toString(){
        return "Book[" + bookId + ", " + title + " by " + author + ", available=" + isAvailable + "]";
    }
}