import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<List<Employee>> departments = List.of(
                List.of(
                        new Employee("Karan", "IT", List.of("Java", "SQL", "Spring")),
                        new Employee("Rahul", "IT", List.of("Python", "SQL"))
                ),
                List.of(
                        new Employee("Priya", "HR", List.of("Communication", "Excel")),
                        new Employee("Neha", "HR", List.of("Excel", "Communication", "Recruitment"))
                ),
                List.of(
                        new Employee("Aman", "Finance", List.of("Excel", "SQL")),
                        new Employee("Riya", "Finance", List.of("SQL", "Java"))
                )
        );

        // One continuous Stream pipeline matching all restrictions
        List<String> result = departments.stream()
                .flatMap(List::stream)
                .filter(emp -> "IT".equals(emp.getDepartment()))
                .map(Employee::getSkills)
                .flatMap(List::stream)
                .distinct()
                .sorted()
                .toList();

        System.out.println(result);
        // Output: [Java, Python, SQL, Spring]
    }
}
class Employee {
    private String name;
    private String department;
    private List<String> skills;

    public Employee(String name, String department, List<String> skills) {
        this.name = name;
        this.department = department;
        this.skills = skills;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public List<String> getSkills() {
        return skills;
    }
}