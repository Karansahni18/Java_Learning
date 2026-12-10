import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter student name :");
        String name = scanner.nextLine();
        System.out.println("Enter age:");
        String ageString = scanner.nextLine();
        System.out.println("Enter height (cm):");
        String heightString = scanner.nextLine();
        System.out.println("Enter weight (kg):");
        String weightString = scanner.nextLine();
        System.out.println("Enter CGPA:");
        String cgpaString = scanner.nextLine();

        try {
            int age = Integer.parseInt(ageString);
            double height = Double.parseDouble(heightString);
            double weight = Double.parseDouble(weightString);
            double cgpa = Double.parseDouble(cgpaString);
            printStudentReport(name, age, height, weight, cgpa);
        } catch (NumberFormatException e) {
            System.out.println("Invalid numeric input");
            return;
        } finally {
            scanner.close();
        }


    }

    public static void printStudentReport(String name, int age, double height,
                                          double weight, double cgpa) {

        System.out.println("Name: " + name);
        System.out.printf("Age : %d years%n" ,age);
        System.out.printf("Height : %.2f cm%n" , height);
        System.out.printf("Weight %.2f kg%n" , weight);
        System.out.println("CGPA: " + cgpa);
    }
}
