import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a number to print table :");
        int n = scanner.nextInt();
        printTable(n);
        scanner.close();
    }

    public static void printTable(int n) {

        int i = 1;
        while(i <= 10) {
            int product = i * n;
            System.out.printf("%d x %d = %d%n" , n , i , product);
            i++;
        }
    }
}
