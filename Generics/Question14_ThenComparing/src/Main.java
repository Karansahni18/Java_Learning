import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee("Ayush", 50000));
        employees.add(new Employee("Karan", 70000));
        employees.add(new Employee("Ayushi", 50000));
        employees.add(new Employee("Hardik", 70000));

        Comparator<Employee> bySalaryThenName =
                Comparator.comparing(Employee::getSalary).
                        thenComparing(Employee::getName);

        employees.sort(bySalaryThenName);
        printEmployees(employees);

        Comparator<Employee> bySalaryDescendingThenName =
                Comparator.comparing(Employee::getSalary).reversed()
                        .thenComparing(Employee::getName);
        employees.sort(bySalaryDescendingThenName);
        printEmployees(employees);
    }

    public static void printEmployees(List<Employee> employees) {
        for (Employee employee : employees) {
            System.out.println(employee);
        }
        System.out.println();
    }
}
