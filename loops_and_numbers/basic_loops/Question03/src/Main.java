import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a number :");
        int n = scanner.nextInt();

        if(n <= 0) {
            System.out.println("Invalid input");
        } else {
            System.out.printf("Even numbers between 1 and %d are%n" , n);
            printEvenNumbers(n);
        }

        scanner.close();
    }

    public static void printEvenNumbers(int n) {
        for(int i = 1; i <= n; i++) {
            if(i % 2 == 0) {
                System.out.println(i);
            } else {
                continue;
            }
        }
    }
}


