import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee("Karan"));
        employees.add(new Employee("Hardik"));
        employees.add(new Employee("Ayush"));
        employees.add(new Employee("Ayushi"));

        Comparator<Employee> byName = Comparator.comparing(Employee::getName);
        employees.sort(byName);
        printEmployees(employees);

        Comparator<Employee> bySalary = Comparator.comparing(Employee::getSalary);
        employees.sort(bySalary);
        printEmployees(employees);

        employees.sort(byName.reversed());
        printEmployees(employees);

        employees.sort(bySalary.reversed());
        printEmployees(employees);

        Comparator<Employee> bySalaryDescending =
                Comparator.comparing(Employee::getSalary).reversed();
        employees.sort(bySalaryDescending);
        printEmployees(employees);
    }

    public static void printEmployees(List<Employee> employees) {

        for (Employee employee : employees) {
            System.out.println(employee);
        }

        System.out.println();
    }
}
