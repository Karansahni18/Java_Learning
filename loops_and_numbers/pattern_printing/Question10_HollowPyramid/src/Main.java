import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner =  new Scanner(System.in);
        System.out.print("Enter size :");
        int size = scanner.nextInt();

        printHollowPyramid(size);
        scanner.close();
    }

    public static void printHollowPyramid(int size){

        if(size <= 0) {
            System.out.println("Invalid size.");
            return;
        }

        for(int row = 1; row <= size; row++) {

            for(int column = 1; column <= size - row; column++) {
                System.out.print("  ");
            }

            for(int column = 1; column <= 2 * row - 1; column++) {
                if(row == 1 || row == size || column == 1 || column == 2 * row - 1) {
                    System.out.print("* ");
                } else  {
                    System.out.print("  ");
                }
            }

            System.out.println();
        }
    }
}
