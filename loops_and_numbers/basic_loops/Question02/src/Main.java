import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a number :");
        int n = scanner.nextInt();

        if(n <= 0) {
            System.out.println("Invalid input");
        } else {
            System.out.printf("Numbers in reverse between 1 and %d are -%n" , n);
            printReverseNumbers(n);
        }

        scanner.close();
    }

    public static void printReverseNumbers(int n) {

        for(int i = n; i >= 1; i--) {
            System.out.println(i);
        }
    }
}
