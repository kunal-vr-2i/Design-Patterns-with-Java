package factory;

public abstract class NotificationFactory {


    public static Notification getNotificationChannel(String input) {
     return switch(input){
         case "EMAIL" : yield new Email();
            default : yield new SMS();
     };
    }


}
