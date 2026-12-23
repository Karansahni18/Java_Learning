import java.util.List;
import java.util.Optional;

class Employee {
    private final int id;
    private final String name;
    private final String department;
    private final double salary;
    private final boolean active;

    public Employee(int id, String name, String department, double salary, boolean active) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.active = active;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public double getSalary() { return salary; }
    public boolean isActive() { return active; }

    @Override
    public String toString() {
        return "Employee{name='" + name + "', dept='" + department + "', salary=" + salary + ", active=" + active + "}";
    }
}

public class Main {

    // Method satisfying the requirements
    public static Optional<Employee> findEligibleEngineeringEmployee(List<Employee> employees) {
        return employees.stream()
                .filter(Employee::isActive)
                .filter(e -> "Engineering".equalsIgnoreCase(e.getDepartment()))
                .filter(e -> e.getSalary() >= 80000)
                .findFirst(); // Short-circuiting terminal operation returning Optional<Employee>
    }

    public static void main(String[] args) {
        // Test Data
        List<Employee> employeeList = List.of(
                new Employee(1, "Aman", "HR", 90000, true),           // Wrong department
                new Employee(2, "Riya", "Engineering", 75000, true),   // Salary too low (< 80000)
                new Employee(3, "Kabir", "Engineering", 95000, false), // Inactive
                new Employee(4, "Meera", "Engineering", 110000, true)  // Matches all criteria!
        );

        // Case 1: Matching case
        Optional<Employee> matchResult = findEligibleEngineeringEmployee(employeeList);

        // Demonstrate safe handling using Optional API
        matchResult.ifPresentOrElse(
                emp -> System.out.println("Found match: " + emp),
                () -> System.out.println("No matching employee found.")
        );

        // Case 2: No-match case
        List<Employee> noMatchList = List.of(
                new Employee(5, "Rahul", "Sales", 100000, true)
        );

        Optional<Employee> noMatchResult = findEligibleEngineeringEmployee(noMatchList);

        noMatchResult.ifPresentOrElse(
                emp -> System.out.println("Found match: " + emp),
                () -> System.out.println("No matching employee found (Safe handling active).")
        );
    }
}