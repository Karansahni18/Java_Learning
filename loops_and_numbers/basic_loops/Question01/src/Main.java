import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a number:");
        int n = scanner.nextInt();

        System.out.printf("The numbers between 1 and %d are%n",n);
        printNumbers(n);
        scanner.close();
    }

    public static void printNumbers(int n) {

        if(n <= 0) {
            System.out.println("Invalid input");
            return;
        }
        for (int i = 1; i <= n; i++) {
            System.out.println(i);
        }
    }
}
