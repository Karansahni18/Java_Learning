import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee("Karan"));
        employees.add(new Employee("Ayush"));
        employees.add(new Employee("Ayushi"));
        employees.add(new Employee("Hardik"));
        employees.add(new Employee("Swastik"));

        Comparator<Employee> byName =
                (employee1, employee2) ->
                        employee1.getName()
                                .compareTo(employee2.getName());

        Comparator<Employee> bySalary =
                (employee1, employee2) ->
                        Integer.compare(
                                employee1.getSalary(),
                                employee2.getSalary()
                        );

        Comparator<Employee> bySalaryDescending =
                (employee1, employee2) ->
                        Integer.compare(
                                employee2.getSalary(),
                                employee1.getSalary()
                        );

        System.out.println("By Name:");
        employees.sort(byName);
        printEmployees(employees);

        System.out.println("By Salary:");
        employees.sort(bySalary);
        printEmployees(employees);

        System.out.println("By Salary Descending:");
        employees.sort(bySalaryDescending);
        printEmployees(employees);

        bySalary.compare(employees.get(0), employees.get(1));
    }

    public static void printEmployees(List<Employee> employees) {

        for (Employee employee : employees) {
            System.out.println(employee);
        }

        System.out.println();
    }
}