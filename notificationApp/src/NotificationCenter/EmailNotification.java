package NotificationCenter;

public class EmailNotification implements Notification {

    @Override
    public String getName() {

        return "Email";
    }

    @Override
    public String send(String message) {

        return "Email delivered through the mail server with body: " + message;
    }
}

