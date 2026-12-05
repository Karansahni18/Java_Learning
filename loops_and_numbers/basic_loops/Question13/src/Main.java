import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int n = scanner.nextInt();

        if(n < 15) {
            System.out.println("No valid output");
        } else {
            System.out.printf("Multiples of 3 & 5 are from 1 to %d :%n" , n);
            printDivisibleByThreeAndFive(n);
        }

        scanner.close();
    }

    public static void printDivisibleByThreeAndFive(int n) {

        for(int i = 15; i <= n; i += 15) {
            System.out.println(i);
        }
    }
}
