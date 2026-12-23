public class EmailSender {
    public void sendEmail(Notification n) {
        System.out.println("[Email] To " + n.getRecipient() + ": " + n.getMessage());
    }
}
