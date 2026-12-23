import java.util.*;
import java.util.stream.Collectors;

record Employee(int id, String name, String department, double salary) {}

public class Main {

    public static Map<Integer, Employee> buildEmployeeMap(List<Employee> employees) {
        return employees.stream()
                .collect(Collectors.toMap(
                        Employee::id,
                        employee -> employee,
                        (existing, replacement) -> {
                            throw new IllegalStateException(
                                    String.format("Duplicate employee ID found: %d for employees '%s' and '%s'",
                                            existing.id(), existing.name(), replacement.name())
                            );
                        }
                ));
    }

    public static void main(String[] args) {
        List<Employee> validList = List.of(
                new Employee(1, "Alice", "Engineering", 75000),
                new Employee(2, "Bob", "HR", 60000)
        );

        Map<Integer, Employee> map = buildEmployeeMap(validList);
        System.out.println("Lookup Map created successfully with size: " + map.size());

        // Test duplicate rejection
        List<Employee> duplicateList = List.of(
                new Employee(1, "Alice", "Engineering", 75000),
                new Employee(1, "Alice Duplicate", "Sales", 80000)
        );

        try {
            buildEmployeeMap(duplicateList);
        } catch (IllegalStateException e) {
            System.out.println("Caught expected exception: " + e.getMessage());
        }
    }
}