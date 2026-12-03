import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a number :");
        int n = scanner.nextInt();

        System.out.println(checkNumber(n));

        scanner.close();
    }

    public static String checkNumber(int number) {

        String s = "";

        if(number > 0) {
            s = "Number " + number +" is positive";
        } else if(number < 0) {
            s = "Number " + number +" is negative";
        } else {
            s = "Number is 0";
        }

        return s;
    }
}
