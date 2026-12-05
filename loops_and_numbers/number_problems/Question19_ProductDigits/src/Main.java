import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number:");
        int n = scanner.nextInt();
        n = Math.abs(n);

        if(n == 0) {
            System.out.printf("Digit product of %d = 0%n" , n);
            return;
        } else {
            System.out.printf("Digit product of %d = %d%n", n, productDigits(n));
        }
        scanner.close();
    }

    public static int productDigits(int n) {

        int product = 1;
        while(n != 0) {
            product *= (n % 10);
            n /= 10;
        }

        return product;
    }
}
