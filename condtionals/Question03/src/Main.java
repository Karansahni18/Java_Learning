import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter you age : ");
        String a = scanner.nextLine();
        int n = Integer.parseInt(a);

        if(n >= 18) {
            System.out.printf("Person is %d years old and is eligible to vote %n" , n);
        } else {
            System.out.printf("Person is %d years old and is not eligible to vote.%n", n);
        }

        scanner.close();
    }
}
