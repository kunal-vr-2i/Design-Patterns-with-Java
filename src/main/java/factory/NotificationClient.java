package factory;

public class NotificationClient {

    public static void main(String args[]) {
        new NotificationClient().processAndNotify("test");
    }

    public void processAndNotify(String input) {
//        Notification notification = new SMS(); this is tight coupled
//         below is example of factory pattern
        Notification notification = NotificationFactory.getNotificationChannel("SMS");
        notification.sendMessage(input);
    }
}
