
class Notification {
    String recipient;
    String message;

    Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    void send() {
        System.out.println("Recipient: " + recipient);
        System.out.println("Message: " + message);
    }
}

class EmailNotification extends Notification {
    String subject;
    boolean attachment;

    EmailNotification(String r, String m, String s, boolean a) {
        super(r, m);
        subject = s;
        attachment = a;
    }

    // Copy constructor
    EmailNotification(EmailNotification e) {
        super(e.recipient, e.message);
        subject = e.subject;
        attachment = e.attachment;
    }

    void send() {
        System.out.println("\nEmail Notification");
        super.send();
        System.out.println("Subject: " + subject);
        System.out.println("Attachment: " + attachment);
    }
}

class SMSNotification extends Notification {
    String phone;
    int limit;

    SMSNotification(String r, String m, String p, int l) {
        super(r, m);
        phone = p;
        limit = l;
    }

    // Copy constructor
    SMSNotification(SMSNotification s) {
        super(s.recipient, s.message);
        phone = s.phone;
        limit = s.limit;
    }

    void send() {
        System.out.println("\nSMS Notification");
        super.send();
        System.out.println("Phone: " + phone);

        if (message.length() > limit) {
            message = message.substring(0, limit);
        }

        System.out.println("SMS Message: " + message);
    }
}

class PushNotification extends Notification {
    String deviceId;
    int priority;

    PushNotification(String r, String m, String d, int p) {
        super(r, m);
        deviceId = d;
        priority = p;
    }

    // Copy constructor
    PushNotification(PushNotification p) {
        super(p.recipient, p.message);
        deviceId = p.deviceId;
        priority = p.priority;
    }

    void send() {
        System.out.println("\nPush Notification");
        super.send();
        System.out.println("Device ID: " + deviceId);
        System.out.println("Priority: " + priority);
    }
}

public class NotificationService {
    public static void main(String[] args) {

        EmailNotification e =
            new EmailNotification("Arun", "Your order is ready",
                                  "Order Update", true);

        SMSNotification s =
            new SMSNotification("Arun", "Your order is ready",
                                "9876543210", 10);

        PushNotification p =
            new PushNotification("Arun", "Your order is ready",
                                 "DEV101", 1);

        // Creating copies
        EmailNotification e2 = new EmailNotification(e);
        SMSNotification s2 = new SMSNotification(s);
        PushNotification p2 = new PushNotification(p);

        e2.send();
        s2.send();
        p2.send();
    }
}
