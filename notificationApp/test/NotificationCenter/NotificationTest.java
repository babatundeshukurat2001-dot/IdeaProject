package NotificationCenter;

import org.testng.annotations.Test;

import static org.testng.AssertJUnit.assertEquals;

public class NotificationTest {

    @Test
    public void testThatIShouldBeAbleTo_SendSMSNotification() {
        SmsNotification sms = new SmsNotification();

        String result = sms.send("Hello");

        assertEquals("Message sent: Hello", result);
    }

    @Test
    public void testThatIShouldBeAbleTo_SendEmailNotification() {
        EmailNotification email = new EmailNotification();

        String result = email.send("Welcome to our application");

        assertEquals("Email sent: Welcome to our application", result);
    }

    @Test
    public void testThatIShouldBeAbleTo_SendPushNotification() {
        PushNotification push = new PushNotification();

        String result = push.send("You have a new update");

        assertEquals(
                "Push notification sent: You have a new update",
                result
        );
    }

    @Test
    public void testThatIShouldBeAble_ToReturnSMSAsNotificationName() {
        SmsNotification sms = new SmsNotification();

        assertEquals("SMS", sms.getName());
    }

    @Test
    public void testThatIShouldBeAbleToReturn_EmailAsNotificationName() {
        EmailNotification email = new EmailNotification();

        assertEquals("Email", email.getName());
    }


}
