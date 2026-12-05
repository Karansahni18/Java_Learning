import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.printf("Enter a number:");
        int n = scanner.nextInt();

        n = Math.abs(n);

        System.out.printf("The smallest digit in %d is %d.%n" , n , smallestDigit(n));
        scanner.close();
    }

    public static int smallestDigit(int n) {

        if(n == 0) {
            return 0;
        }

        int smallestDigit = Integer.MAX_VALUE;
        while(n > 0) {
            int digit = n % 10;
//            if(digit < largestDigit) {
//                largestDigit = digit;
//            }
            smallestDigit = Math.min(digit, smallestDigit);
            n /= 10;
        }

        return smallestDigit;
    }
}
