
class NotificationQ4 {
    protected void sendNotification(String message) {
        System.out.println("General Notification: " + message);
    }
}

class EmailNotificationQ4 extends NotificationQ4 {
    @Override
    public void sendNotification(String message) {
        System.out.println("Email Notification: " + message);
    }
}

class SMSNotificationQ4 extends NotificationQ4 {
    @Override
    public void sendNotification(String message) {
        System.out.println("SMS Notification: " + message);
    }
}

class PushNotificationQ4 extends NotificationQ4 {
    @Override
    public void sendNotification(String message) {
        System.out.println("Push Notification: " + message);
    }
}

public class NotificationSystemQ4 {

    static void send(NotificationQ4 n) {
        n.sendNotification("Welcome!");
    }

    public static void main(String[] args) {

        send(new EmailNotificationQ4());
        send(new SMSNotificationQ4());
        send(new PushNotificationQ4());
    }
}
