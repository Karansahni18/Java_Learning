import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a number from 0-9 :");
        int number = scanner.nextInt();

        String s = numberToWord(number);

        if(!s.equals("Invalid Number")) {
            System.out.printf("Number %d is equal to %s.%n" ,  number, s);
        } else {
            System.out.println("Invalid number entered");
        }

        scanner.close();
    }

    public static String numberToWord(int number) {

        return switch(number) {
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
            default -> "Invalid Number";
        };
    }
}
