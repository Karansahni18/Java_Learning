import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter first number : ");
        int a = scanner.nextInt();

        System.out.println("Enter second number : ");
        int b = scanner.nextInt();

        System.out.println("Enter third number : ");
        int c = scanner.nextInt();

        if(a >= b && a >= c) {
            System.out.printf("Number %d is greater than %d and %d.\n", a, b, c);
        } else if(b >= a && b >= c) {
            System.out.printf("Number %d is greater than %d and %d.\n", b, a, c);
        } else {
            System.out.printf("Number %d is greater than %d and %d.\n", c, a, b);
        }

        scanner.close();
    }
}
