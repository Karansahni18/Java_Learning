import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your numer: ");
        int number = scanner.nextInt();
        number = Math.abs(number);

        System.out.printf("Even digits sum of %d = %d%n" , number , sumEvenDigits(number));
        scanner.close();
    }

    public static int sumEvenDigits(int number) {

        int sum = 0;
        while(number > 0) {
            int digit = number % 10;
            if(digit % 2 == 0) {
                sum += digit;
            }
            number /= 10;
        }

        return sum;
    }
}
