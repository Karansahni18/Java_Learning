import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a number :");
        int n = scanner.nextInt();

        if(n <= 0) {
            System.out.println("Invalid input");
        } else {
            System.out.printf("The number of odd numbers between 1 and %d are : %d.%n",n,countOddNumbers(n));
        }

        scanner.close();
    }

    public static int countOddNumbers(int n) {

        int count = 0;
        for(int i = 1; i <= n; i += 2) {
            count++;
        }

        return count;
    }
}
