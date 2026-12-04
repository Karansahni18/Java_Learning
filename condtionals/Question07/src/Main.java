import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the year : ");

        int year = scanner.nextInt();

        if((year % 4 == 0) && (year % 100 != 0)) {
            System.out.printf("%d is a leap year", year);
        } else if((year % 100 == 0) && (year % 400 == 0)) {
            System.out.printf("%d is a leap year", year);
        } else {
            System.out.printf("%d is not a leap year", year);
        }

        scanner.close();
    }
}
