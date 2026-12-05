import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a decimal number : ");
        int number = scanner.nextInt();

        number = Math.abs(number);
        System.out.printf("Binary representation of %d = %s%n" , number,decimalToBinary(number));
        scanner.close();

    }

    public static String decimalToBinary(int number) {

        StringBuilder binary = new StringBuilder();

        if(number == 0) {
            return "0";
        }
        while (number != 0) {
            int remainder = number % 2;
            binary.append(remainder);
            number = number / 2;
        }

        return binary.reverse().toString();
    }
}
