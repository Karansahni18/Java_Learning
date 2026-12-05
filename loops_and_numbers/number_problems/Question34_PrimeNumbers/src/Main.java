import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter start number :");
        int start = scanner.nextInt();
        System.out.print("Enter end number :");
        int end = scanner.nextInt();

        printPtimeNumbers(start,end);

        scanner.close();

    }

    public static void printPtimeNumbers(int start,int end) {

        if(start < 0 || end < 0 || start > end) {
            System.out.println("Invalid input");
            return;
        }

        boolean found = false;

        for(int i = start; i <= end; i++) {

            if(isPrime(i)) {
                System.out.println(i);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No prime numbers found.");
        }
    }

    public static boolean isPrime(int number) {
        if(number <= 1) {
            return false;
        }

        for(int i = 2; i * i <= number / 2; i++) {
            if(number % i == 0) {
                return false;
            }
        }

        return true;
    }
}
