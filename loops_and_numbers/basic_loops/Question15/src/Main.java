import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("How many numbers do you want to enter?");
        int count = scanner.nextInt();

        System.out.printf("Average of 4 numbers = %.2f" , calculateAverage(count,scanner));

        scanner.close();

    }

    public static double calculateAverage(int count , Scanner scanner) {

        int i = 1;
        int sum = 0;

        double average = 0;
        while(i <= count) {
            System.out.printf("Enter %d number :" , i);
            int number = scanner.nextInt();
            sum += number;
            if(i == count) {
                average = (double) sum/i;
            }
            i++;
        }

        return average;
    }
}
