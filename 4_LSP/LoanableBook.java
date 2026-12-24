public class LoanableBook extends Book {
    private boolean available = true;

    public LoanableBook(String id, String title) {
        super(id, title);
    }

    public boolean isAvailable() {
        return available;
    }

    public void borrow() {
        available = false;
    }

    public void giveBack() {
        available = true;
    }
}