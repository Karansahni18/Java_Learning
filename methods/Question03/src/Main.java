import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your makrs :");
        int n = scanner.nextInt();

        System.out.println("Your marks are " + n + ". So you got grade " + calculateGrade(n) + ".");

        scanner.close();
    }

    public static char calculateGrade(int marks) {

        return (marks >= 90 ? 'A' : marks >= 80 ? 'B' : marks >= 70 ? 'C' : marks >= 60 ? 'D' : 'F');
    }
}
