import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your First Number : ");
        double a = scanner.nextDouble();

        System.out.println("Enter your Second Number : ");
        double b = scanner.nextDouble();

        if(a > b) {
            System.out.printf("Number %.2f is greater than %.2f%n" , a , b);
        } else if(a < b) {
            System.out.printf("Number %.2f is greater than %.2f%n" , b , a);
        } else {
            System.out.printf("Number %.2f is equal to %.2f%n" , a , b);
        }
    }
}
