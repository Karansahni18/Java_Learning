import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class Main {

    public static void main(String[] args) {

        Set<Employee> employees = new HashSet<>();

        Employee employee = new Employee("E101", "Karan");

        employees.add(employee);

        System.out.println(employees.contains(employee));

//        employee.setEmployeeId("E999");

        System.out.println(employees.contains(employee));
        System.out.println(employees.remove(employee));
        System.out.println(employees.size());
    }
}

class Employee {

    private final String employeeId;
    private final String name;

    public Employee(String employeeId, String name) {
        this.employeeId = employeeId;
        this.name = name;
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Employee other)) {
            return false;
        }

        return Objects.equals(employeeId, other.employeeId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(employeeId);
    }

    @Override
    public String toString() {
        return employeeId + " - " + name;
    }
}