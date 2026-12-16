import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>(List.of(
                new Employee(104, "Karan", 25, 75000),
                new Employee(101, "Amit", 30, 75000),
                new Employee(103, "Rahul", 25, 60000),
                new Employee(102, "Priya", 25, 60000),
                new Employee(105, "Neha", 30, 60000)
        ));

        Comparator<Employee> comparator =
                Comparator.comparingDouble(Employee::getSalary).reversed()
                        .thenComparingInt(Employee::getAge)
                        .thenComparing(Employee::getName)
                        .thenComparingInt(Employee::getId);

        employees.sort(comparator);

        employees.forEach(System.out::println);
    }
}

class Employee {

    private final int id;
    private final String name;
    private final int age;
    private final double salary;


    Employee(int id, String name, int age, double salary) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return String.format("%-6s %-3d %.0f (ID: %d)", name, age, salary, id);
    }
}