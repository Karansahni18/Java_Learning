import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your numer: ");
        int number = scanner.nextInt();
        number = Math.abs(number);

        System.out.printf("Odd digits sum of %d = %d%n" , number , sumOddDigits(number));
        scanner.close();
    }

    public static int sumOddDigits(int number) {

        int sum = 0;
//        while(number > 0) {
//            int digit = number % 10;
//            if(digit % 2 != 0) {
//                sum += digit;
//            }
//            number /= 10;
//        }
        for(int i = number; i > 0; i /= 10) {
            int digit = i % 10;
            if(digit % 2 != 0) sum += digit;
        }

        return sum;
    }
}
