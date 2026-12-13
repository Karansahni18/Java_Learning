public class Main {

    public static void main(String[] args) {

        Employee employee =
                new Employee("Karan", 50000);

        employee.displayEmployee();

        System.out.println();

        employee.increaseSalary(10);

        employee.increaseSalary(-5);

        employee.increaseSalary(200);

        System.out.println();

        employee.displayEmployee();
    }
}