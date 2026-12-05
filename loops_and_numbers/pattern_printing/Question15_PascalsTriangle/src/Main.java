import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter size of binary triangle:");
        int size1 = scanner.nextInt();
        System.out.print("Enter size of pascals triangle:");
        int size2 = scanner.nextInt();

        printBinaryTriangle(size1);
        printPascalsTriangle(size2);
        scanner.close();
    }

    public static void printPascalsTriangle(int size) {

        if(size <= 0) {
            System.out.println("Invalid size.");
            return;
        }


        for(int row = 0; row < size; row++) {
            for(int col = 0; col <= row; col++) {

                int value = (printFactorial(row)) / (printFactorial(row - col) * printFactorial(col));
                System.out.print(value+ " ");
            }
            System.out.println();
        }

    }

    public static void printBinaryTriangle(int size) {

        if(size <= 0) {
            System.out.println("Invalid size.");
            return;
        }


        for(int row = 1; row <= size; row++) {
            for(int col = 1; col <= row; col++) {

                System.out.print(((row + col + 1) % 2) + " ");
            }
            System.out.println();
        }

    }

    public static int printFactorial(int number) {

        int factorial = 1;
        for(int i = 1; i <= number; i++) {
            factorial *= i;
        }

        return factorial;
    }

}
