import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the digit :");
        int n = scanner.nextInt();
        if(n < 1) {
            System.out.println("Invalid input");
            scanner.close();
            return;
        }
        System.out.printf("Sum between 1 and %d is equals to %d.%n" , n , sumToN(n));
        scanner.close();
    }

    public static int sumToN(int n) {
        int sum = 0;
        for(int i = 1; i <= n; i++) {
            sum += i;
        }

        return sum;
    }
}
