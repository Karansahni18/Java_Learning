import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        readNumbers(scanner);
        scanner.close();
    }

    public static void readNumbers(Scanner scanner){

        int count = 0;
        double sum = 0;

        do {

            try{
                System.out.print("Enter a number: ");
                double num = scanner.nextDouble();

                if(num < 0){
                    break;
                }
                sum += num;
                count++;
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please try again.");
                scanner.nextLine();
            }
        } while (true);

        if (count == 0) {
            System.out.println("No valid numbers entered.");
            return;
        }

        double average = sum /count;
        System.out.printf("Total Numbers : %d%n" , count);
        System.out.printf("Sum : %.2f%n" , sum);
        System.out.printf("Average : %.2f%n" , average);
    }
}
