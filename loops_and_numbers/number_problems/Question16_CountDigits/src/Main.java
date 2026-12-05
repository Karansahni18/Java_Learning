import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a number:");
        int number = scanner.nextInt();

        if(number < 0) {
            System.out.println("Invalid input");
        } else {
            System.out.printf("%d has %d digits.%n" , number , countDigits(number));
        }

        scanner.close();

    }

    public static int countDigits(int number) {

        int count = 1;
        while(number > 9) {
            number /= 10;
            count++;
        }

        return count;
    }
}
