import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        List<Employee> employees = List.of(
                new Employee(101, "Karan", "IT", 70000),
                new Employee(102, "Rahul", "HR", 50000),
                new Employee(103, "Priya", "IT", 80000),
                new Employee(104, "Aman", "HR", 55000),
                new Employee(105, "Neha", "IT", 75000),
                new Employee(106, "Ravi", "Finance", 90000)
        );;

        Map<String, List<Employee>> employeesByDepartment = new HashMap<>();

        for(Employee e : employees) {
            employeesByDepartment.computeIfAbsent(e.getDepartment(), k ->
                    new ArrayList<>()).add(e);
        }

        employeesByDepartment.forEach((k, v) -> {
            System.out.println(k + " -> " + v);
        });

        Map<String, Integer> departmentSalary = new HashMap<>();
        for(Employee e : employees) {
            departmentSalary.merge(e.getDepartment(), e.getSalary(), Integer::sum);
        }

        departmentSalary.forEach((dept, totalSalary) ->
                System.out.println(dept + " → " + totalSalary)
        );
    }
}

class Employee {
    private final int id;
    private final String name;
    private final String department;
    private final int salary;

    public Employee(int id, String name, String department, int salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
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

    public int getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return name;
    }
}