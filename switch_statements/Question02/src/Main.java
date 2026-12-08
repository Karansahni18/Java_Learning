import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a number between 1-12 :");
        int number = scanner.nextInt();

        System.out.printf("Number %d means %s" , number , getMonthName(number));
        scanner.close();
    }

    public static String getMonthName(int month) {

        return switch(month) {
            case 1 :
                yield "January";
                case 2 :
                yield "February";
                case 3 :
                yield "March";
                case 4 :
                yield "April";
                case 5 :
                yield "May";
                case 6 :
                yield "June";
                case 7 :
                    yield "July";
                    case 8 :
                        yield "August";
                        case 9 :
                        yield "September";
                        case 10 :
                        yield "October";
                        case 11 :
                        yield "November";
                        case 12 :
                        yield "December";
                        default:
                            yield "Invalid month";
        };
    }
}
