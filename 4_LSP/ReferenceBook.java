
public class ReferenceBook extends Book {
    public ReferenceBook(String id, String title) {
        super(id, title);
    }

    public boolean canBeBorrowed() {
        return false;
    }
}