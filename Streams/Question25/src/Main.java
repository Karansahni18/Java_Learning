import java.util.List;

public class Main {

    record Employee(int id, String name, String department,
                    double salary, boolean active) {}

    public static void main(String[] args) {

    }

    public static double averageActiveSalary(List<Employee> employees) {

        if (employees == null) {
            return 0.0;
        }

        return employees.stream()
                .filter(Employee::active)
                .mapToDouble(Employee::salary)
                .average()
                .orElse(0.0);
    }
}
