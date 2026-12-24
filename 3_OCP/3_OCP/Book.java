public class Book {
    protected String id;
    protected String title;
    protected boolean available = true;

    public Book(String id, String title) {
        this.id = id;
        this.title = title;
    }

    public String getTitle() { return title; }
    public boolean isAvailable() { return available; }

    public void borrow() {
        available = false;
    }

    public void giveBack() {
        available = true;
    }
}
