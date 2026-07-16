import java.util.*;

@FunctionalInterface
interface Notifier{
    void send(String message);

    default void sendFormatted(String message){
        log("Formating your message....");
        send(formatMessage(message));
    }

    static String formatMessage(String message){
        return "[Notification] " + message.toUpperCase();
    }

    private void log(String msg){
        System.out.println("[Log:] " + msg);
    }
}

interface UrgentNotifier {}

class Email implements Notifier {
    public void send(String message) {
        System.out.println("Sending Email: " + message);
    }
}

class SMS implements Notifier {
    public void send(String message) {
        System.out.println("Sending SMS: " + message);
    }
}

class PushNotification implements Notifier, UrgentNotifier{
    public void send(String message){
        System.out.println("Push Notification Snet:" + message);
    }
}

public class NotificationSystem{
    public static void main(String[] args) {
     Notifier lambdaEmail = (msg) -> {System.out.println("Lambda Email:" + msg);};
     Notifier lambdaSms = (msg) -> {System.out.println("Lambda SMS:" + msg);};
     Notifier lambdaPushNotifier = (msg) -> {System.out.println("Lambda Push Notification:" + msg);};

     Notifier email = new Email();
     Notifier sms = new SMS();
     Notifier pushmsg = new PushNotification();

     List<Notifier> plist = Arrays.asList(lambdaEmail,lambdaSms,lambdaPushNotifier,email,sms,pushmsg);

     for(Notifier n1 : plist){
        n1.send("Error 404 Not Found");
        if(n1 instanceof UrgentNotifier){
            System.out.println("Urgent Notification via " + n1.getClass().getSimpleName());
        }
     }
        System.out.println("\n\n");
        System.out.println("24CE017-Kavya ");
    }
}
