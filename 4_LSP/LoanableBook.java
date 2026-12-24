public class LoanableBook extends Book implements Borrowable {
    private boolean available = true;

    public LoanableBook(String id, String title) {
        super(id, title);
    }

    @Override
    public boolean isAvailable() {
        return available;
    }

    @Override
    public void borrow() {
        available = false;
    }

    @Override
    public void giveBack() {
        available = true;
    }
}