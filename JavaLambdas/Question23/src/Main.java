import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>(Arrays.asList(
                new Employee("Karan", "IT", 80000, 24),
                new Employee("Rahul", "HR", 60000, 28),
                new Employee("Priya", "IT", 80000, 22),
                new Employee("Aman", "HR", 60000, 25),
                new Employee("Neha", "IT", 95000, 30)
        ));

        Comparator<Employee> sorter1 =
                Comparator.comparingDouble((Employee::getSalary)).reversed()
                        .thenComparingInt(Employee::getAge).
                        thenComparing(Employee::getName);

        Comparator<Employee> sorter2 =
                Comparator.comparing((Employee::getDepartment))
                        .thenComparing(Comparator.comparingDouble(Employee::getSalary).reversed()).
                        thenComparing(Employee::getName);

        employees.sort(sorter1);
        employees.forEach(System.out::println);

        System.out.println();
        employees.sort(sorter2);
        employees.forEach(System.out::println);
    }
}
class Employee {
    private String name;
    private String department;
    private double salary;
    private int age;

    public Employee(String name, String department, double salary, int age) {
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return String.format("%-6s | %-3s | %7.1f | %d", name, department, salary, age);
    }
}