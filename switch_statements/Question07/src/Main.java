import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter month number :");
        int month = scanner.nextInt();

        if(month < 1 || month >12) {
            System.out.println("Invalid month number");
        } else {
            System.out.printf("Month %d season is %s.%n" , month , getSeason(month));
        }

        scanner.close();
    }

    public static String getSeason(int month) {

        return switch(month) {

            case 12,1,2 -> "Winter";
            case 3,4,5 -> "Spring";
            case 6,7,8 -> "Summer";
            case 9,10,11 -> "Autumn";
            default -> throw new IllegalStateException();        };
    }
}
