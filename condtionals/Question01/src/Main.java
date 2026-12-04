import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Enter your number : ");
        int n = input.nextInt();

        if(n > 0) {
            System.out.printf("Number %d is positive." , n);
        } else if(n == 0) {
            System.out.printf("Number %d is zero." , n);
        } else {
            System.out.printf("Number %d is Negative." , n);
        }
    }
}
