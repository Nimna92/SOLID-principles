public class EmailSender implements NotificationSender {
    @Override
    public void send(Notification n) {
        System.out.println("[Email] To " + n.getRecipient() + ": " + n.getMessage());
    }
}
