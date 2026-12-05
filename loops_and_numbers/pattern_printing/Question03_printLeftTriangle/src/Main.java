import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner =  new Scanner(System.in);
        System.out.print("Enter size :");
        int size = scanner.nextInt();

        printLeftTriangle(size);
        scanner.close();
    }

    public static void printLeftTriangle(int size) {

        if(size <= 0) {
            System.out.println("Invalid size.");
            return;
        }

        for(int row = 1; row <= size; row++) {
            for(int column = 1; column <= row; column++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
