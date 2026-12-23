import java.util.List;

public class Main {
    record Employee(String name) {}

    record Department(String name, List<Employee> employees) {}

    public static void main(String[] args) {

    }

    public static List<String> getEmployeeNames(
            List<Department> departments) {

        if(departments == null) {
            return List.of();
        }

        return departments.stream()
                .flatMap(dept -> dept.employees != null ? dept.employees.stream() : null)
                .map(Employee::name)
                .filter(name -> name != null && name.length() > 4)
                .map(String::toUpperCase)
                .distinct()
                .sorted()
                .toList();
    }
}
