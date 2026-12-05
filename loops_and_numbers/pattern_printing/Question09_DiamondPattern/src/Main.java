import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner =  new Scanner(System.in);
        System.out.print("Enter size :");
        int size = scanner.nextInt();

        printDiamond(size);
        scanner.close();
    }

    public static void printDiamond(int size) {

        if(size <= 0) {
            System.out.println("Invalid size.");
            return;
        }

        for(int row = 1; row <= size; row++) {

            for(int coulmn = 1; coulmn <= size - row ; coulmn++) {
                System.out.print("  ");
            }

            for(int column = 1; column <= 2 * row - 1; column++) {
                System.out.print("* ");
            }

            System.out.println();

        }
        for(int row = 2; row <= size; row++) {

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
