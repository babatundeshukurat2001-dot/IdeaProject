package NotificationCenter;

public class SmsNotification implements Notification {

    @Override
    public String getName() {
        return "SMS";
    }

    @Override
    public String send(String message) {
        return "Message sent: " + message;
    }
}
