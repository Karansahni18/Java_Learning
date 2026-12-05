import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your number :");
        int number = scanner.nextInt();

        if(!isPrime(number)) {
            System.out.printf("%d is not a Prime Number%n" , number);
        } else {
            System.out.printf("%d is a Prime Number%n" , number);
        }

        scanner.close();
    }

    public static boolean isPrime(int number) {

        if(number <= 1) {
            return false;
        }

        for(int i = 2; i <= Math.sqrt(number); i++) {
            if(number % i == 0) {
                return false;
            }
        }

        return true;
    }
}
