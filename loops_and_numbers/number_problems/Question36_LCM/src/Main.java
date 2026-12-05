import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter First Number:");
        int a = scanner.nextInt();
        System.out.print("Enter Second Number:");
        int b = scanner.nextInt();

        System.out.printf("LCM of %d and %d = %d%n",a,b,lcm(a,b));

        scanner.close();
    }

    public static int lcm(int a, int b) {

        if(a <= 0 || b <= 0) {
            System.err.println("Error: Invalid input");
            return 0;
        }

        int max = Math.max(a, b);

        for(int i = max; true; i+= max) {
            if(i % a == 0 && i % b == 0) {
                return i;
            }
        }
    }
}
