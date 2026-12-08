import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter month :");
        int month = scanner.nextInt();

        System.out.println("Enter year :");
        int year = scanner.nextInt();

        if(month < 1 || month > 12){
            System.out.println("Invalid month");
        } else {
            System.out.printf("Number of days in month %d and year %d are %d.%n",month,year,getDaysInMonth(month,year));
        }
        scanner.close();
    }

    public static int getDaysInMonth(int month, int year) {

        boolean isLeapYear = ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0));

        return switch(month) {

            case 1,3,5,7,8,10,12 -> 31;
            case 2 -> isLeapYear ? 29 : 28;
            case 4,6,9,11 -> 30;
            default -> throw new IllegalArgumentException();
        };
    }
}
