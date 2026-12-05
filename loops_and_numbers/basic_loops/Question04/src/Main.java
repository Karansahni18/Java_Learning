import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a number :");
        int n = scanner.nextInt();

        if(n <= 0) {
            System.out.println("Invalid input");
        } else {
            System.out.printf("Odd numbers between 1 and %d are%n" , n);
            printOddNumbers(n);
        }

        scanner.close();
    }

    public static void printOddNumbers(int n) {
        for(int i = 1; i <= n; i += 2) {
            System.out.println(i);
        }
    }
}


