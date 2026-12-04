import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your age :");
        int age = scanner.nextInt();

        String s = (age >= 18 ? "Can Drive Car" : "Can't Drive Car");
        System.out.println(s);

        scanner.close();
    }
}
