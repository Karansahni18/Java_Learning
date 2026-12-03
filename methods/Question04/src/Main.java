import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter first number :");
        int a = scanner.nextInt();
        System.out.println("Enter second number :");
        int b = scanner.nextInt();
        System.out.println("Enter third number :");
        int c = scanner.nextInt();

        System.out.printf("Number %d is the largest" , largest(a,b,c));
    }

    public static int largest(int a, int b, int c) {

        if(a >= b && a >= c) {
            return a;
        } else if(b >= a && b >= c) {
            return b;
        }  else {
            return c;
        }
    }
}
