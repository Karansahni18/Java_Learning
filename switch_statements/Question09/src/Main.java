import java.util.Scanner;

public class Main {


    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your grade :");
        char grade = scanner.next().charAt(0);

        int meaning = getPoints(grade);

        System.out.printf("Grade %c means %d.%n" , Character.toUpperCase(grade), meaning);

        scanner.close();

    }

    public static int getPoints(char grade) {

        return switch (Character.toUpperCase(grade)) {
            case 'A' -> 100;
            case 'B' -> 80;
            case 'C' -> 60;
            case 'D' -> 40;
            case 'F' -> 0;
            default -> throw new IllegalArgumentException("Invalid Grade.");

        };
    }


}
