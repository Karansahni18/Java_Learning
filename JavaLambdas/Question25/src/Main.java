import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Employee> employees = List.of(
                new Employee("Karan", "IT", 85000, 24),
                new Employee("Rahul", "HR", 60000, 28),
                new Employee("Priya", "IT", 95000, 26),
                new Employee("Aman", "IT", 85000, 30),
                new Employee("Neha", "HR", 75000, 23),
                new Employee("Riya", "IT", 95000, 26),
                new Employee("Arjun", "Finance", 90000, 29),
                new Employee("Vikas", "IT", 70000, 21)
        );

        List<String> result = employees.stream()
                // 1. Filter by department, salary, and age
                .filter(e -> "IT".equals(e.getDepartment()))
                .filter(e -> e.getSalary() >= 80000)
                .filter(e -> e.getAge() >= 25)
                // 2. Peek to demonstrate laziness (tracks elements that passed the filters)
                .peek(e -> System.out.println("Processing filtered employee: " + e.getName()))
                // 3. Transform Employee to String (Name)
                .map(Employee::getName)
                // 4. Remove duplicate names
                .distinct()
                // 5. Sort names alphabetically
                .sorted()
                // 6. Limit to the first 3 names
                .limit(3)
                // 7. Collect into a List
                .toList(); // Note: use .collect(Collectors.toList()) if on Java versions below 16

        System.out.println("Final Result: " + result);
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
}