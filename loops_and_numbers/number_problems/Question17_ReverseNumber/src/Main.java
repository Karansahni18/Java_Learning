import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a number:");
        int number = scanner.nextInt();

        System.out.printf("Reverse of %d is %d.%n" , number , reverseNumber(number));

        scanner.close();
    }

    public static int reverseNumber(int number) {

        int reversed = 0;
        for(int i = number; i != 0; i /= 10) {
            reversed = ((reversed * 10) + (i % 10));
        }

        return reversed;
    }
}
