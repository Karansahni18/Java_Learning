import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a number :");
        int n = scanner.nextInt();

        if(n < 0) {
            System.out.println("Invalid input");
        } else {
            System.out.printf("The factorial of a number %d is %d.%n" , n , factorial(n));
        }

        scanner.close();
    }

    public static long factorial(int n) {

        long factorial = 1;
        int i = 1;

        while(i <= n) {
            factorial *= (long) i;
            i++;
        }

        return factorial;
    }
}
