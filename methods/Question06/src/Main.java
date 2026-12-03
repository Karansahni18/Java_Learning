import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a number: ");
        int n = scanner.nextInt();
        if(n < 1) {
            System.out.println("Invalid input");
            return;
        }
        System.out.printf("Number of even numbers between 1 and %d are %d.%n" , n , countEvenNumbers(n));

        scanner.close();
    }

    public static int countEvenNumbers(int n) {

        int count = 0;
        if(n % 2 == 0) {
            count = ((n -1)/2) + 1;
        } else {
            count =  (n - 1) / 2;
        }

        return count;
    }
}
