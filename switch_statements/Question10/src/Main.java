import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number to order :");
        int n = scanner.nextInt();

        System.out.printf("Your order %s is getting ready. %n" , getMenuItem(n));

        scanner.close();
    }

    public static String getMenuItem(int choice) {

        return switch(choice) {
            case 1 -> "Burger";
            case 2 -> "Pizza";
            case 3 -> "Pasta";
            case 4 -> "Sandwich";
            default -> throw new IllegalArgumentException("Invalid choice");
        };
    }
}
