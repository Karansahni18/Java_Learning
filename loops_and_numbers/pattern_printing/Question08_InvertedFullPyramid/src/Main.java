import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner =  new Scanner(System.in);
        System.out.print("Enter size :");
        int size = scanner.nextInt();

        printInvertedFullPyramid(size);
        scanner.close();
    }

    public static void printInvertedFullPyramid(int size) {

        if(size <= 0) {
            System.out.println("Invalid size.");
            return;
        }

        for(int row = 1; row <= size; row++) {

            for(int column = 1; column <= row - 1; column++) {
                System.out.print("  ");
            }

            for(int column = 1; column <= (2 * size + 1) - (2 * row); column++) {
                System.out.print("* ");
            }

            System.out.println();
        }
    }
}
