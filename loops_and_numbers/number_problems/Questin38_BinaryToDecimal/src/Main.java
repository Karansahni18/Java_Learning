import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter binary number : ");
        long binaryNumber = scanner.nextLong();

        System.out.printf("Decimal representation of %d = %d%n", binaryNumber, binaryToDecimal(binaryNumber));
        scanner.close();
    }

    public static int binaryToDecimal(long binary) {

        int power = 0;
        int decimal = 0;
        for(long i = binary; i != 0; i /= 10 ) {
            int digit = (int)(i % 10);
            if(digit != 0 && digit != 1) {
                System.out.println("Invalid binary number.");
                return -1;
            }
            decimal += (int) (digit * Math.pow(2, power++));
        }

        return decimal;
    }
}
