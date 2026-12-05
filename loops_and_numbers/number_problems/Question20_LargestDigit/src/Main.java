import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.printf("Enter a number:");
        int n = scanner.nextInt();

        n = Math.abs(n);

        System.out.printf("The largest digit in %d is %d.%n" , n , largestDigit(n));
        scanner.close();
    }

    public static int largestDigit(int n) {

        int largestDigit = 0;
        while(n > 0) {
            int digit = n % 10;
            largestDigit = Math.max(digit, largestDigit);
            n /= 10;
        }

        return largestDigit;
    }
}
