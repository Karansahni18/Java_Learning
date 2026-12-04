import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);


        boolean isNumber = false;
        do  {

            try {
                System.out.println("Enter your number : ");

                String a = scanner.nextLine();
                int n = Integer.parseInt(a);
                if (n % 2 == 0) {
                    System.out.printf("Number %d is Even", n);
                } else {
                    System.out.printf("Number %d is Odd", n);
                }
                isNumber = true;
            } catch (NumberFormatException e) {
                System.out.println("Try again");

            }
        } while (!isNumber);

        scanner.close();
    }
}
