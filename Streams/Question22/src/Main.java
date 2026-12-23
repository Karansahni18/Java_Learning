import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {

    record Employee(int id, String name, String department, double salary, boolean active) {}
    record DepartmentReport(long activeCount, double totalSalary, double averageSalary) {}

    public static void main(String[] args) {

        List<Employee> employees = List.of(
                new Employee(1, "Alice", "Engineering", 90000, true),
                new Employee(2, "Bob", "Engineering", 80000, false), // Inactive
                new Employee(3, "Charlie", "HR", 50000, true),
                new Employee(4, "Diana", "Finance", 60000, false)   // Entirely inactive department
        );

        Map<String, DepartmentReport> report = generateReport(employees);
        report.forEach((dept, rep) ->
                System.out.println(dept + " -> Active Count: " + rep.activeCount() +
                        ", Total: " + rep.totalSalary() +
                        ", Avg: " + rep.averageSalary())
        );
    }

    public static Map<String, DepartmentReport> generateReport(List<Employee> employees) {
        return employees.stream().collect(
                Collectors.groupingBy(
                        Employee::department,
                        Collectors.collectingAndThen(
                                Collectors.filtering(Employee::active, Collectors.summarizingDouble(Employee::salary)),
                                stats -> new DepartmentReport(
                                        stats.getCount(),
                                        stats.getSum(),
                                        stats.getCount() > 0 ? stats.getAverage() : 0.0
                                )
                        )
                )
        );
    }
}
