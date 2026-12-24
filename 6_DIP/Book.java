public abstract class Book {
    protected String id;
    protected String title;

    public Book(String id, String title) {
        this.id = id;
        this.title = title;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
}