package NotificationCenter;

public class PushNotification implements Notification {

    @Override
    public String getName() {

        return "Push Notification";
    }

    @Override
    public String send(String message) {
        return "Push notification displayed on the user's device: " + message;
    }

}
