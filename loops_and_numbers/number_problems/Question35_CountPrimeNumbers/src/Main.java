import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter start number :");
        int start = scanner.nextInt();
        System.out.print("Enter end number :");
        int end = scanner.nextInt();

        System.out.printf("There are %d prime numbers between %d and %d.%n", countPrimeNumbers(start, end) ,start, end);


        scanner.close();

    }

    public static int countPrimeNumbers(int start,int end) {


        if(start < 0 || end < 0 || start > end) {
            System.out.println("Negative numbers are considered invalid");
            return 0;
        }

        int count = 0;

        for(int i = start; i <= end; i++) {

            if(isPrime(i)) {
//                System.out.println(i);
                count++;
            }
        }


        return count;
    }

    public static boolean isPrime(int number) {
        if(number <= 1) {
            return false;
        }

        for(int i = 2; i * i <= number; i++) {
            if(number % i == 0) {
                return false;
            }
        }

        return true;
    }
}
