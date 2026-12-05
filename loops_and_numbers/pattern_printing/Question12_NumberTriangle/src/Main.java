import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter size :");
        int size = scanner.nextInt();

        printNumberTriangle(size);
        scanner.close();
    }

    public static void printNumberTriangle(int size) {

        if(size <= 0) {
            System.out.println("Invalid size.");
            return;
        }


        for(int row = 1; row <= size; row++) {
            int number = 1;
            for(int col = 1; col <= row; col++) {

                System.out.print(number++ + " ");
            }
            System.out.println();
        }

    }
}
