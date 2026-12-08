import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your grade :");
        char grade = scanner.next().charAt(0);

        String meaning = gradeMeaning(grade);

        if(!meaning.equals("Invalid Grade")) {
            System.out.printf(
                    "Your grade %c means %s.%n",
                    Character.toUpperCase(grade),
                    meaning
            );
        } else {
            System.out.println("Invalid grade entered.");
        }

        scanner.close();

    }

    public static String gradeMeaning(char grade) {

        return switch(Character.toUpperCase(grade)) {
            case 'A' -> "Excellent";
            case 'B' -> "Good";
            case 'C' -> "Average";
            case 'D' -> "Poor";
            case 'F' -> "Fail";
            default -> "Invalid Grade";

        };
    }
}
