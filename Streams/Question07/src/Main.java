import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>(List.of(
                new Employee("Karan",23,30000),
                new Employee("Ayush",25,61000),
                new Employee("Ayushi",25,37000),
                new Employee("Jalaj",28,30000)
                ,new Employee("Saurav",23,60000)
                ,new Employee("Tanmay",28,80000)

          )
        );

        List<String> employeesStream = employees
                .stream()
                .filter(e -> e.getAge() >= 25)
                .filter(e -> e.getSalary() > 60000)
                .map(Employee::getName)
                .map(String::toUpperCase)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
        System.out.println(employeesStream);
    }
}

class Employee {
    private final String name;
    private final int age;
    private final double salary;
    public Employee(String name, int age, double salary) {
        this.name = name;
        this.age = age;
        this.salary = salary;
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
}