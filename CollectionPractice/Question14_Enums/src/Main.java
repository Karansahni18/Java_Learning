import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        Day today = Day.MONDAY;
        System.out.println("Today is " + today);

        printDays();
        System.out.println();
        System.out.println(Arrays.toString(Day.values()));



        switch(today) {
            case SATURDAY -> System.out.println("Weekend");
            case SUNDAY -> System.out.println("Weekend");
            default ->  System.out.println("Weekday");
        }

        String input = "FRIDAY";
        System.out.println(Day.valueOf(input));
        System.out.println();
        printOrdinal();


        printAction(TrafficLight.RED);
        System.out.println(TrafficLight.GREEN);
        System.out.println(TrafficLight.YELLOW);
    }

    public static void printDays() {

        for(Day day : Day.values()) {
            System.out.println(day);
        }
    }

    public static void printOrdinal() {

        for(Day day : Day.values()) {
            System.out.println(day + " : " + day.ordinal());
        }
    }

    public static void printAction(TrafficLight light) {

        switch(light) {
            case RED -> System.out.println("Stop");
            case YELLOW -> System.out.println("Slow Down");
            default -> System.out.println("Go");
        }
    }

    public static void printPriority(Level level) {
        switch(level) {
            case LOW -> System.out.println("Low priority");
            case MEDIUM -> System.out.println("Medium priority");
            default -> System.out.println("High priority");
        }
    }

    public static void processPayment(PaymentStatus status) {
        switch(status) {
            case PENDING -> System.out.println("Waiting...");
            case PAID -> System.out.println("Payment Successful");
            default -> System.out.println("Try again");
        }
    }
}
