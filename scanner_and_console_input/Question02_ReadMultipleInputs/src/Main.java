import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your full name:");
        String name = scanner.nextLine();
        System.out.print("Enter your age:");
        int age = scanner.nextInt();
        System.out.print("Enter your height (cm):");
        double height = scanner.nextDouble();
        System.out.print("Enter your weight(kg):");
        double weight = scanner.nextDouble();

        System.out.println("=".repeat(9) + " Student Details " + "=".repeat(9));
        System.out.printf("Name %6s %s%n" ,":" , name);
        System.out.printf("Age %7s %d years%n" ,":" , age);
        System.out.printf("Height %4s %.2f%n" ,":" , height);
        System.out.printf("Weight %4s %.2f%n" ,":" , weight);
        System.out.println("=".repeat(35));
        scanner.close();
    }
}
