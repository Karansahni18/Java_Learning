import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your marks : ");
        int n = scanner.nextInt();
        if(n >= 40 && n <= 100) {
            System.out.printf("Marks %d means you're Pass" , n);
        } else if(n > 100 || n < 0) {
            System.out.printf("Marks %d are not in Valid Range", n);
        } else {
            System.out.printf("Marks %d means you're Fail", n);
        }
    }
}
