import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your number :");
        int number = scanner.nextInt();

        if(!isPerfectNumber(number)) {
            System.out.printf("%d is not a perfect number" , number);
        } else {
            System.out.printf("%d is a perfect number" , number);
        }
        scanner.close();
    }

    public static boolean isPerfectNumber(int number) {
        if(number < 1) {
            return false;
        }

        int sum = 0;
        for(int i = 1; i <= number/2; i++) {
            if(number % i ==0) {
                sum += i;
            }
        }
        return sum == number;
    }
}
