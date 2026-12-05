import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your first number :");
        int firstNumber = scanner.nextInt();
        System.out.println("Enter your second number :");
        int secondNumber = scanner.nextInt();

        firstNumber = Math.abs(firstNumber);
        secondNumber = Math.abs(secondNumber);

        System.out.printf("The gcd of %d and %d is %d.%n" , firstNumber, secondNumber, gcd(firstNumber, secondNumber));
        scanner.close();
    }

    public static int gcd(int a, int b) {

        int gcd = 1;
        for(int i = 1; i <= Math.min(a,b); i++) {
            if(a % i == 0 && b % i == 0) {
                gcd = i;
            }
        }

        return gcd;
    }
}
