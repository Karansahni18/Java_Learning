import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee("Karan"));
        employees.add(new Employee("Hardik"));
        employees.add(new Employee("Ayush"));
        employees.add(new Employee("Ayushi"));

        Comparator<Employee> bySalary = new Comparator<>() {

            @Override
            public int compare(Employee o1, Employee o2) {

                return Integer.compare(o1.getSalary() , o2.getSalary());
            }
        };

        Comparator<Employee> bySalary1 = (o1,o2) ->
                Integer.compare(o1.getSalary() , o2.getSalary());

        Comparator<Employee> byName = new Comparator<Employee>() {
            @Override
            public int compare(Employee o1, Employee o2) {

                return o1.getName().compareTo(o2.getName());
            }
        };

        Comparator<Employee> bySalaryDescending =
                (employee1, employee2) ->
                        Integer.compare(
                                employee2.getSalary(),
                                employee1.getSalary()
                        );

        employees.sort(bySalaryDescending);
        printEmployees(employees);
        employees.sort(bySalary);
        printEmployees(employees);
        employees.sort(byName);
        printEmployees(employees);
        employees.sort(bySalary1);
        printEmployees(employees);
    }

    public static void printEmployees(List<Employee> employees) {

        for (Employee employee : employees) {
            System.out.println(employee);
        }

        System.out.println();
    }
}
