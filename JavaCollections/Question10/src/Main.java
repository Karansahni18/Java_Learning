import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class Main {

    public static void main(String[] args) {
        List<Employee> employees = List.of(
                new Employee(101, "Karan", "IT"),
                new Employee(102, "Rahul", "HR"),
                new Employee(101, "Karan", "IT"),
                new Employee(103, "Priya", "IT"),
                new Employee(102, "Rahul", "HR")
        );

        Set<Employee> orderedUniqueEmployees = new LinkedHashSet<>(employees);

        for(Employee e : orderedUniqueEmployees) {
            System.out.println(e);
        }
    }
}

class Employee {
    private final int id;
    private String name;
    private String department;

    public Employee(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }


    public String getDepartment() {
        return department;
    }


    @Override
    public String toString() {
        return "%s %s %s".formatted(id, name, department);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Employee employee = (Employee) o;
        return getId() == employee.getId();
    }

    @Override
    public int hashCode() {
        return getId();
    }
}