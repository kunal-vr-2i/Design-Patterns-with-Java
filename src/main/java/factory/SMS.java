package factory;

public class SMS implements Notification{
    @Override
    public void sendMessage(String message) {
        System.out.println("SMS notification");
    }
}
