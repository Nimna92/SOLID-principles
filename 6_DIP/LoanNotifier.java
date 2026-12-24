// Only reason to change: the messages sent to members
public class LoanNotifier implements LoanNotifications {
    private final NotificationSender sender;

    public LoanNotifier(NotificationSender sender) {
        this.sender = sender;
    }

    public void notifyBorrowed(Loan loan) {
        send(loan.getMember(), "You borrowed " + loan.getBook().getTitle());
    }

    public void notifyReturned(Loan loan, double fine) {
        send(loan.getMember(),
                "You returned " + loan.getBook().getTitle() + ". Fine: Rs. " + fine);
    }

    private void send(Member member, String message) {
        sender.send(new Notification(member.getEmail(), message));
    }
}
