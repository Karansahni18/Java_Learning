import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a number:");
        int number = scanner.nextInt();


        if(!isPalindrome(number)) {
            System.out.printf("The given number %d is not a palindrome.%n" , number);
        } else {
            System.out.printf("The given number %d is a palindrome.%n" , number);
        }
        scanner.close();
    }

    public static int reverseNumber(int number) {

        int reversed = 0;
        for(int i = number; i != 0; i /= 10) {
            reversed = ((reversed * 10) + (i % 10));
        }

        return reversed;
    }

    public static boolean isPalindrome(int number) {
        return number == reverseNumber(number);
    }
}
