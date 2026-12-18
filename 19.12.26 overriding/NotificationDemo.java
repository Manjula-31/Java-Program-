
class Notification {
    protected void sendNotification(String message) {
        System.out.println("General Notification: " + message);
    }
}

class EmailNotification extends Notification {
    @Override
    public void sendNotification(String message) {
        System.out.println("Email Notification: " + message);
    }
}

class SMSNotification extends Notification {
    @Override
    public void sendNotification(String message) {
        System.out.println("SMS Notification: " + message);
    }
}

class PushNotification extends Notification {
    @Override
    public void sendNotification(String message) {
        System.out.println("Push Notification: " + message);
    }
}

public class NotificationDemo {

    static void notifyUser(Notification n, String message) {
        n.sendNotification(message);
    }

    public static void main(String[] args) {

        Notification n;

        n = new EmailNotification();
        notifyUser(n, "Welcome!");

        n = new SMSNotification();
        notifyUser(n, "Your OTP is 1234");

        n = new PushNotification();
        notifyUser(n, "New message received");
    }
}
