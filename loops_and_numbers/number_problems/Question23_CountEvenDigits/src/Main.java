import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a number:");
        int n = scanner.nextInt();
        n = Math.abs(n);

        System.out.printf("Number of even digits in %d is %d.%n" , n , countEvenDigits(n));
        scanner.close();
    }

    public static int countEvenDigits(int n) {

        int count = 0;
        if( n == 0) {
            return 1;
        }
        while (n != 0) {
            int digit = n % 10;
            if (digit % 2 == 0) {
                count++;
            }
            n /= 10;
        }

        return count;
    }
}
