import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int n = scanner.nextInt();

        if(n < 1) {
            System.out.println("Invalid input");
        } else {
            System.out.printf("Number of multiples of 3 between 1 and %d = %d%n" , n , countMultiplesOfThree(n));
        }
        scanner.close();
    }

    public static int countMultiplesOfThree(int n) {
        int count = 0;
        for (int i = 3; i <= n; i += 3) {
            count++;
        }

        return count;
    }
}
