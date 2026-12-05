import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your number :");
        int number = scanner.nextInt();
        number = Math.abs(number);

        System.out.printf("The factors of %d are :%n" , number);
        printFactors(number);

        scanner.close();
    }

    public static void printFactors(int number) {

        if(number == 0) {
            System.out.println("Invalid input");
            return;
        }
        for(int i = 1; i <= number; i++) {
            if(number % i == 0) {
                System.out.println(i);
            }
        }
    }
}
