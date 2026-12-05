import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a number :");
        int number = scanner.nextInt();

        if(number < 1) {
            System.out.println("Invalid input");
        } else {
            System.out.printf("Sum of even numbers between 2 and %d is = %d%n" , number , sumEvenNumbers(number));
        }
        scanner.close();

    }

    public static int sumEvenNumbers(int n) {

        int sum = 0;
        for(int i =2; i <= n; i += 2) {
            sum += i;
        }

        return sum;
    }
}
