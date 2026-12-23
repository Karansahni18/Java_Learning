import java.util.List;

class Employee {

    private final String name;
    private final double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }
}

public class Main {
    public static void main(String[] args) {
        List<Employee> employees = List.of(
                new Employee("Karan", 45000),
                new Employee("Rahul", 70000),
                new Employee("Ayush", 55000),
                new Employee("Jalaj", 40000)
        );

        double total = employees.stream()
                .filter(e -> e.getSalary() > 50000)
                .map(Employee::getSalary)
                .reduce(0.0, Double::sum);

        System.out.println(total);
    }
}