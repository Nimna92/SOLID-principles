
import java.time.LocalDateTime;

public class Notification {
    private int notificationId;
    private String recipient;
    private String message;
    private String type;
    private LocalDateTime sentAt;

    public Notification(int notificationId, String recipient, String message, String type, String sentAt){
        this.notificationId = notificationId;
        this.recipient = recipient;
        this.message = message;
        this.type = type;
        this.sentAt = LocalDateTime.now();
    }

    public int getNotificationId() {return notificationId; }
    public String getRecipient() {return recipient; }
    public String getMessage() {return message; }
    public String getType() {return type; }
    public LocalDateTime getSentAt() {return sentAt; }

    @Override 
    public String toString(){
        return "Notification [" + notificationId +"," + type + "  ->" + recipient + message + "]" ;
    }
}
