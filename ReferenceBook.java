// LSP VIOLATION: a ReferenceBook is a Book, but it cannot be used like one.
public class ReferenceBook extends Book {
    public ReferenceBook(String id, String title) {
        super(id, title);
    }

    @Override
    public void borrow() {
        throw new UnsupportedOperationException("Reference books cannot be borrowed!");
    }
}
