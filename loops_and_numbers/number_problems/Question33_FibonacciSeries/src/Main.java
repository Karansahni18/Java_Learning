import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter number of terms :");
        int terms = scanner.nextInt();

        printFibonacci(terms);
        scanner.close();
    }

    public static void printFibonacci(int terms) {

        if (terms <= 0) {
            System.out.println("Invalid number of terms");
            return;
        }
        int i = 1;
        int firstTerm = 0;
        int secondTerm = 1;
        while (i <= terms) {

            System.out.println(firstTerm);

            int nextTerm = firstTerm + secondTerm;
            firstTerm = secondTerm;
            secondTerm = nextTerm;
            i++;

        }
    }
}
