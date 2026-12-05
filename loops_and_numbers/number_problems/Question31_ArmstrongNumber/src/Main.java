import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

//        boolean x = isArmstrongNumber(153);
//        System.out.println(x);
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your number :");
        int number = scanner.nextInt();

        if(!isArmstrongNumber(number)){
            System.out.format("Number %d is not an Armstrong number.%n" , number);
        } else {
            System.out.println(String.format("Number %d is an Armstrong number.%n", number));
        }

        scanner.close();
    }

    public static boolean isArmstrongNumber(int number) {

        int powerNumber = 0;
        int b = number;
        int count = 1;

        if(number < 0) {
            return false;
        }

        while (b > 9) {
            count++;
            b = b / 10;
        }
//        System.out.println(count);
//        System.out.println(number);
        for(int i = number; i != 0; i /= 10) {

            powerNumber += (int) Math.pow(i % 10 , count);
        }
//        System.out.println(powerNumber);

        return powerNumber == number;
    }
}
