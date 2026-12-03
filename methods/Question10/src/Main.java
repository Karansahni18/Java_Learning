import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your first number :");
        double a = scanner.nextDouble();

        System.out.println("Enter your second number :");
        double b = scanner.nextDouble();

        System.out.printf("Sum of numbers %f and %f is %f.%n" , a , b , add(a,b));
        System.out.printf("Subtraction of numbers %f and %f is %f.%n" , a , b , subtract(a,b));
        System.out.printf("Multiplication of numbers %f and %f is %f.%n" , a , b , multiply(a,b));

        if(b == 0) {
            System.out.println("Cannot divide by zero");
        } else {
            System.out.printf("Division of number %f and %f is %f.%n", a, b, divide(a, b));
        }
        scanner.close();
    }

    public static double add(double a, double b) {
        return a + b;
    }

    public static double subtract(double a, double b) {
        return a - b;
    }

    public static double multiply(double a, double b) {
        return a * b;
    }

    public static double divide(double a, double b) {
        return a / b;
    }
}
