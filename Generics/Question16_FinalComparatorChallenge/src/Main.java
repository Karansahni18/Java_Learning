import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee("Karan", 75000, "Finance"));
        employees.add(new Employee("Ayushi", 50000, "Finance"));
        employees.add(new Employee("Ayush", 80000, "IT"));
        employees.add(new Employee("Hardik", 80000, "IT"));
        employees.add(new Employee("Swastik", 60000, "IT"));
        employees.add(new Employee("Rahul", 50000, "Finance"));
        employees.add(new Employee("Aman", 50000, "HR"));
        employees.add(new Employee("Sakshi", 80000, "HR"));
        employees.add(new Employee("Sakshi", 80000, "HR"));

        Comparator<Employee> employeeComparator =
                Comparator.comparing(Employee::getDepartment)
                        .thenComparing(Comparator.comparing(Employee::getSalary)
                                .reversed()).
                        thenComparing(Employee::getName)
                        .thenComparing(Employee::getEmployeeId);

        employees.sort(employeeComparator);
        printEmployees(employees);
    }

    public static void printEmployees(List<Employee> employees) {
        for (Employee employee : employees) {
            System.out.println(employee);
        }
        System.out.println();
    }
}
