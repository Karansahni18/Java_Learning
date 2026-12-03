import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter radius of circle :");
        double radius = scanner.nextDouble();

        System.out.println("Enter length of rectangle :");
        double length = scanner.nextDouble();

        System.out.println("Enter width of rectangle :");
        double width = scanner.nextDouble();

        if(radius < 0) {
            System.out.println("Radius must be positive.");
        } else {
            System.out.printf("Area of circle is %.2f.%n" , calculateArea(radius));
        }

        if(length < 0 || width < 0) {
            System.out.println("Length or Width must be positive.");
        } else {
            System.out.printf("Area of rectangle is %.2f.%n" , calculateArea(length, width));
        }
        scanner.close();
    }

    public static double calculateArea(double radius) {

        return Math.PI * radius * radius;
    }

    public static double calculateArea(double length , double width) {
        return length * width;
    }
}
