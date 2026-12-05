import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter base : ");
        int base = scanner.nextInt();
        System.out.print("Enter exponent : ");
        int exponent = scanner.nextInt();

        System.out.printf("%d raised to the power %d = %d%n", base , exponent , power(base,exponent));
        scanner.close();

    }

    public static long power(int base, int exponent) {
        if(exponent < 0) {
            System.err.println("Invalid exponent");
            return -1;
        }

        long result = 1;
        int count = 0;
        while (count < exponent) {
            result *= base;
            count++;
        }

        return result;
    }
}
