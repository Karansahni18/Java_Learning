import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your number :");
        int number = scanner.nextInt();

        if(number < 0 || !isStrongNumber(number)) {
            System.out.printf("Number %d is either invalid input or not a strong number.%n" , number);
        } else {
            System.out.printf("Number %d is a strong number.%n", number);
        }

        scanner.close();

    }

    public static boolean isStrongNumber(int number) {

        int strongNumber = 0;
        int i = number;
        while (i > 0) {
            strongNumber += factorial(i % 10);
            i /= 10;
        }

        System.out.printf("Number %d factorial sum = %d%n ", number, strongNumber);
        return strongNumber == number;
    }

    public static int factorial(int number) {

        int factorial = 1;
        for(int i = number; i != 0; i--) {
            factorial *= i;
        }

        return factorial;
    }
}
