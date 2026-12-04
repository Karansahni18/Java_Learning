import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your marks");
        int marks = scanner.nextInt();

        if(marks < 0 || marks > 100) {
            System.out.println("Invalid marks");
        } else if(marks >= 90 ) {
            System.out.println("You got A");
        } else if(marks >= 80 ) {
            System.out.println("You got B");
        } else if(marks >= 70 ) {
            System.out.println("You got C");
        }else if(marks >= 60 ) {
            System.out.println("You got D");
        } else {
            System.out.println("You got F");
        }

        scanner.close();
    }
}
