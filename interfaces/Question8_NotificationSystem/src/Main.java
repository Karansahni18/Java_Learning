import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Notifier emailNotifier = (recipient, message) -> {
            System.out.printf("Sending Email to %s%n" , recipient);
            System.out.printf("Message : %s%n" , message );
        };

        Notifier smsNotifier = (recipient, message) -> {
            System.out.printf("Sending SMS to %s%n" , recipient);
            System.out.printf("Message : %s%n" , message );
        };

        Notifier pushNotifier = (recipient, message) -> {
            System.out.printf("Sending PUSH Notification to %s%n" , recipient);
            System.out.printf("Message : %s%n" , message );
        };

        sendNotification(
                emailNotifier,
                "karan@gmail.com",
                "Your order has been shipped!"
        );


        sendNotification(
                smsNotifier,
                "9876543210",
                "Your OTP is 4582"
        );

        List<Notifier> notifiers = new ArrayList<>();

        notifiers.add(emailNotifier);
        notifiers.add(smsNotifier);
        notifiers.add(pushNotifier);

        for(Notifier notifier : notifiers) {
            sendNotification(
                    notifier,
                    "Karan",
                    "This is a notification!"
            );

            System.out.println("-".repeat(30));
        }
    }

    public static void sendNotification(Notifier notifier ,
                                        String recipient , String message) {

        notifier.send(recipient, message);
    }
}
