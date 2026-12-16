
class Notification {
    String recipient;
    String message;

    Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    // Copy constructor
    Notification(Notification n) {
        this.recipient = n.recipient;
        this.message = n.message;
    }

    void send() {
        System.out.println("Sending notification to: " + recipient);
        System.out.println("Message: " + message);
    }
}

// Email Notification
class EmailNotification extends Notification {
    String subject;
    boolean attachment;

    EmailNotification(String recipient, String message,
                      String subject, boolean attachment) {
        super(recipient, message);
        this.subject = subject;
        this.attachment = attachment;
    }

    // Copy constructor
    EmailNotification(EmailNotification e) {
        super(e);
        this.subject = e.subject;
        this.attachment = e.attachment;
    }

    @Override
    void send() {
        System.out.println("\n--- Email Notification ---");
        super.send();
        System.out.println("Subject: " + subject);
        System.out.println("Attachment: " + attachment);
    }
}

// SMS Notification
class SMSNotification extends Notification {
    String phoneNumber;
    int characterLimit;

    SMSNotification(String recipient, String message,
                    String phoneNumber, int characterLimit) {
        super(recipient, message);
        this.phoneNumber = phoneNumber;
        this.characterLimit = characterLimit;
    }

    // Copy constructor
    SMSNotification(SMSNotification s) {
        super(s);
        this.phoneNumber = s.phoneNumber;
        this.characterLimit = s.characterLimit;
    }

    @Override
    void send() {
        System.out.println("\n--- SMS Notification ---");

        String smsMessage = message;

        if (smsMessage.length() > characterLimit) {
            smsMessage = smsMessage.substring(0, characterLimit);
        }

        System.out.println("Recipient: " + recipient);
        System.out.println("Phone Number: " + phoneNumber);
        System.out.println("Message: " + smsMessage);
        System.out.println("Character Limit: " + characterLimit);
    }
}

// Push Notification
class PushNotification extends Notification {
    String deviceId;
    String priority;

    PushNotification(String recipient, String message,
                     String deviceId, String priority) {
        super(recipient, message);
        this.deviceId = deviceId;
        this.priority = priority;
    }

    // Copy constructor
    PushNotification(PushNotification p) {
        super(p);
        this.deviceId = p.deviceId;
        this.priority = p.priority;
    }

    @Override
    void send() {
        System.out.println("\n--- Push Notification ---");
        super.send();
        System.out.println("Device ID: " + deviceId);
        System.out.println("Priority: " + priority);
    }
}

// Main Class
public class NotificationService {
    public static void main(String[] args) {

        String msg = "Your order has been shipped successfully!";

        // Sending the same message through all three channels
        EmailNotification email =
            new EmailNotification("Arun", msg, "Order Update", true);

        SMSNotification sms =
            new SMSNotification("Arun", msg, "9876543210", 25);

        PushNotification push =
            new PushNotification("Arun", msg, "DEV101", "High");

        email.send();
        sms.send();
        push.send();

        // Resending notifications as copies
        System.out.println("\n===== Resending Copies =====");

        EmailNotification emailCopy = new EmailNotification(email);
        SMSNotification smsCopy = new SMSNotification(sms);
        PushNotification pushCopy = new PushNotification(push);

        emailCopy.send();
        smsCopy.send();
        pushCopy.send();
    }
}
