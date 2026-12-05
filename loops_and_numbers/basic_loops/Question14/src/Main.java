import java.util.Scanner;


public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int largest = largestNumber(scanner);

        System.out.printf("Largest number = %d%n" , largest);
        scanner.close();
    }

    public static int largestNumber(Scanner scanner) {


        int largest = Integer.MIN_VALUE;
        for(int i = 1; i <= 5; i++) {
            System.out.printf("Enter %d number :%n",i);
            int n = scanner.nextInt();
            if(n > largest) {
                largest = n;
            }
        }
        return largest;
    }
}
