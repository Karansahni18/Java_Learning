import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Color first letter :");

        char color = scanner.next().charAt(0);

        String meaning = trafficSignal(color);

        if(!meaning.equals("Unknown")) {
            System.out.printf("This color means %s.%n", meaning);
        } else {
            System.out.println("Invalid traffic signal.");
        }
        scanner.close();
    }

    public static String trafficSignal(char signal) {

        return switch (Character.toUpperCase(signal)) {
            case 'R' -> "Stop";
            case 'Y' -> "Ready";
            case 'G' -> "Go";
            default -> "Unknown";
        };
    }
}
