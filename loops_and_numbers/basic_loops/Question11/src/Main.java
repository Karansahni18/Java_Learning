import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a number :");
        int number = scanner.nextInt();

        if(number < 1) {
            System.out.println("Invalid input");
        } else {
            System.out.printf("Sum of odd numbers between 1 and %d = %d%n" , number , sumOddNumbers(number));
        }
        scanner.close();

    }

    public static int sumOddNumbers(int n) {

        int sum = 0;
        for(int i =1; i <= n; i += 2) {
            sum += i;
        }

        return sum;
    }
}
