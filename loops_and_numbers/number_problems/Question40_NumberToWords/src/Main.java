import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your number : ");
        int number = scanner.nextInt();

        numberToWords(number);
        scanner.close();
    }

    public static int getDigitCount(int number) {
        if(number < 0) {
            return -1;
        }

        int sum = 1;
        while(number != 0) {
            number /= 10;
            if(number == 0) {
                break;
            }
            sum++;
        }

        return sum;
    }

    public static int reverse(int number) {

        int reverse = 0;
        while(number != 0) {
            int lastDigit = number % 10;
            reverse = reverse * 10 + lastDigit;
            number /= 10;
        }

        return reverse;
    }

    public static void numberToWords(int number) {
        if(number < 0) {
            System.out.println("Invalid Value");
            return;
        }

        int numberDigitCount = getDigitCount(number);
        int numberReverse = reverse(number);
        int reverseNumberCount = getDigitCount(numberReverse);

        while(numberReverse != 0) {
            int digit = numberReverse % 10;
            String s = switch(digit) {
                case 0 -> "Zero";
                case 1 -> "One";
                case 2 -> "Two";
                case 3 -> "Three";
                case 4 -> "Four";
                case 5 -> "Five";
                case 6 -> "Six";
                case 7 -> "Seven";
                case 8 -> "Eight";
                case 9 -> "Nine";
                default -> "Invalid Value";
            };
            System.out.println(s);
            numberReverse /= 10;
        }

        if(number == 0) {
            System.out.println("Zero");
            return;

        }


        for(int i = 0; i < (numberDigitCount - reverseNumberCount); i++) {
            System.out.println("Zero");
        }
    }
}
