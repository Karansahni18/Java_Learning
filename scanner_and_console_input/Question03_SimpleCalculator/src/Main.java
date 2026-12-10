import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double firstNumber = scanner.nextDouble();
        System.out.print("Enter second number: ");
        double secondNumber = scanner.nextDouble();
        System.out.print("Enter operator(+,-,*,/): ");
        char operator = scanner.next().charAt(0);

        System.out.printf("%.2f %s %.2f = %.2f\n", firstNumber, operator, secondNumber, calculate(firstNumber, secondNumber, operator));
        scanner.close()    ;
    }

    public static double calculate(double firstNumber, double secondNumber,char operator) {
        if (operator == '+') {
            return firstNumber + secondNumber;
        } else if (operator == '-') {
            return firstNumber - secondNumber;
        } else if (operator == '*') {
            return firstNumber * secondNumber;
        } else if (operator == '/' && secondNumber != 0) {
            return firstNumber / secondNumber;
        } else if (secondNumber == 0) {
            System.out.println("Error: Division by zero is not allowed");
            return -1;
        } else {
            System.out.println("Error: Invalid operator");
            return -1;
        }
     }
}
