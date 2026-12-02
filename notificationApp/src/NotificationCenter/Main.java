package NotificationCenter;

public class Main {

    public static void main(String[] args) {

        Notification sms = new SmsNotification();
        Notification email = new EmailNotification();
        Notification push = new PushNotification();

        System.out.println(sms.send("Hello, how are you?"));

        System.out.println(email.send("Welcome to our application"));

        System.out.println(push.send("You have a new notification"));

    }
}