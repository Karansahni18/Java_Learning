import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee("Karan" , 75000 , "Finance" ));
        employees.add(new Employee("Ayushi" , 50000 , "Finance" ));
        employees.add(new Employee("Ayush" , 80000 , "IT" ));
        employees.add(new Employee("Hardik" , 80000 , "IT" ));
        employees.add(new Employee("Swastik" , 60000 , "IT" ));

        Comparator<Employee> employeeComparator =
                Comparator.comparing(Employee::getDepartment)
                        .thenComparing(
                                Comparator.comparing(Employee::getSalary)
                                        .reversed()
                        )
                        .thenComparing(Employee::getName);;


        employees.sort(employeeComparator);

        printEmployess(employees);

    }

    public static void printEmployess(List<Employee> employees) {
        for (Employee employee : employees) {
            System.out.println(employee);
        }
        System.out.println();
    }
}
