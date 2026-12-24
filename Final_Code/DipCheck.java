import java.util.ArrayList;
import java.util.List;

public class DipCheck {
    public static void run() {
        List<String> records = new ArrayList<>();
        List<Notification> messages = new ArrayList<>();
        LoanStore store = new LoanStore(records::add);
        FineCalculator fines = new FineCalculator();
        fines.registerRule(new StaffFineRule());
        LoanService service = new LoanService(store, fines, new LoanNotifier(messages::add));
        LoanableBook book = new LoanableBook("T1", "Algorithms");
        Member member = new Member("T2", "Sam", "sam@example.org", "STAFF");

        service.issueBook(book, member);
        require(!book.isAvailable() && store.getAll().size() == 1, "Issue did not open a loan");
        service.returnBook(book, 3);
        require(book.isAvailable() && store.getAll().isEmpty(), "Return did not close the loan");
        require(records.equals(List.of("Loan of Algorithms to Sam",
                "Return of Algorithms, fine Rs. 15.0")), "Incorrect saved records");
        require(messages.size() == 2 &&
                messages.stream().allMatch(n -> n.getRecipient().equals(member.getEmail())) &&
                messages.get(0).getMessage().equals("You borrowed Algorithms") &&
                messages.get(1).getMessage().equals("You returned Algorithms. Fine: Rs. 15.0"),
                "Incorrect notifications");
        System.out.println("PASS: in-memory adapters captured both records and notifications; staff fine Rs. 15.0.");
    }

    private static void require(boolean passed, String message) {
        if (!passed) {
            throw new AssertionError(message);
        }
    }
}
