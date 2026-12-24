// Only reason to change: the messages sent to members
public class LoanNotifier {
    private EmailSender emailSender = new EmailSender(); // left for Member 5 (DIP)

    public void notifyBorrowed(Loan loan) {
        send(loan.getMember(), "You borrowed " + loan.getBook().getTitle());
    }

    public void notifyReturned(Loan loan, double fine) {
        send(loan.getMember(),
                "You returned " + loan.getBook().getTitle() + ". Fine: Rs. " + fine);
    }

    private void send(Member member, String message) {
        emailSender.sendEmail(new Notification(member.getEmail(), message));
    }
}
