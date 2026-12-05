import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter size :");
        int size = scanner.nextInt();

        printReverseNumberTriangle(size);
        scanner.close();
    }

    public static void printReverseNumberTriangle(int size) {

        if(size <= 0) {
            System.out.println("Invalid size.");
            return;
        }


        for(int row = 1; row <= size; row++) {
            for(int col = 1; col <= row; col++) {

                System.out.print((row + 1 - col) + " ");
            }
            System.out.println();
        }

    }
}
