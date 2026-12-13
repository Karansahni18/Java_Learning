import java.util.Random;

public class Main {

    public static void main(String[] args) {

        Random random = new Random();

        for (int i = 1; i <= 10; i++) {

            Employee employee = getRandomEmployee(random.nextInt(4) + 1);

            System.out.println("======================");
            System.out.println("Employee #" + i);

            employee.work();

            employee.calculateBonus();

            System.out.println("======================\n");
        }
    }

    public static Employee getRandomEmployee(int number) {

        // TODO

        if(number == 1) {
            return new Developer();
        } else if(number == 2) {
            return new Manager();
        } else if(number == 3) {
            return new Tester();
        } else {
            return new Designer();
        }
    }
}