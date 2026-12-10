import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        findMinMax(scanner);

        scanner.close();
    }

    public static void findMinMax(Scanner scanner) {

        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        boolean hasValidInput = false;

        while (true) {
            System.out.print("Enter a number (Q to quit):");
            String num = scanner.nextLine();
            if (num.equalsIgnoreCase("Q")) {
                break;
            }

             try {

                int number = Integer.parseInt(num);
                hasValidInput = true;
                if (number < min) {
                    min = number;
                }
                if (number > max) {
                    max = number;
                }

            } catch(NumberFormatException e) {

                System.out.println("Invalid input!");
            }
        }

        if (hasValidInput) {
            System.out.println("Smallest Number: " + min); // Fixed label
            System.out.println("Largest Number: " + max);
        } else {
            System.out.println("No numbers were entered.");
        }
    }
}
