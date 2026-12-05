import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a number :");
        int n = scanner.nextInt();

        if(n <= 1) {
            System.out.println("Invalid input");
        } else {
            System.out.printf("The number of even numbers between 2 and %d are : %d.%n",n,countEvenNumbers(n));
        }

        scanner.close();
    }

    public static int countEvenNumbers(int n) {

        int count = 0;
        for(int i = 2; i <= n; i += 2) {
            count++;
        }

        return count;
    }
}
