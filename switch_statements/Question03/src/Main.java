import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your first number :");
        double a =  scanner.nextDouble();
        System.out.println("Enter your second number :");
        double b = scanner.nextDouble();

        System.out.println("Enter your operation :");
        char operation =  scanner.next().charAt(0);

        if(operation == '+' || operation == '-' || operation == '*' || operation == '/'){
            if(operation == '/' && b == 0) {
                System.out.printf("%f means Invalid Solution.%n" , calculate(a,b,operation));
            } else {
                System.out.printf("%f %c %f is equals to %.2f.%n" , a,operation,b,calculate(a,b,operation));
            }
        } else {
            System.out.println("Invalid operation input");

        }

        scanner.close();


    }

    public static double calculate(double a, double b, char operator) {

        return switch (operator) {
            case '+' -> a + b;
            case '-' -> a - b;
            case '*' -> a * b;
            case '/' -> {
                if(b == 0) {
                    yield -1;
                } else {
                    yield a / b;
                }
            }
            default -> -1;
        };
    }
}
