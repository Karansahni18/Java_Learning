import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your age : ");
        int age = scanner.nextInt();

        if(canVote(age)) {
            System.out.println("You're eligible to vote.");
        } else {
            System.out.println("You're not eligible to vote.");
        }

        scanner.close();
    }

    public static boolean canVote(int age) {

        return age >= 18;
    }
}
