import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a number :");
        int n = scanner.nextInt();

        if(n < 0 ) {
            System.out.println("Invalid input");
        } else {
            System.out.printf("Sum of numbers between 1 to %d is : %d%n" , n , sumToN(n));
        }

        scanner.close();
    }

    public static int sumToN(int n) {
        int sum = 0;
        int i = 1;
        while(i <= n) {
            sum += i;
            i++;
        }

        return sum;
    }
}
