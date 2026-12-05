import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter size :");
        int size = scanner.nextInt();

        printHollowSquare(size);
        scanner.close();
    }

    public static void printHollowSquare(int size) {

        if(size <= 0) {
            System.out.println("Invalid size.");
            return;
        }

        for(int row = 1; row <= size; row++) {
            for(int column = 1; column <= size; column++) {

                if(row == 1 || row == size || column == 1 || column == size) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
