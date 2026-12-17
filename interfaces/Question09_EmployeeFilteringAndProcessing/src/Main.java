import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        EmployeeProcessor printEmployee = (employee) -> {
            System.out.printf("Id: %s | Name: %s | Department: %s | Salary: %.2f%n" ,
                    employee.getId(), employee.getName(),
                    employee.getDepartment(), employee.getSalary());
        };

        EmployeeProcessor giveRaise = employee -> {
            employee.increaseSalary(10);
        };

        EmployeeProcessor printITEmployees = employee -> {

            if("IT".equals(employee.getDepartment())) {
                System.out.printf("ID: %s | Name: %s | Department: %s | Salary: %.2f%n",
                        employee.getId() , employee.getName() ,
                        employee.getDepartment(), employee.getSalary());
            }
        };

        EmployeeProcessor printHighSalaryEmployees = employee -> {

            if (employee.getSalary() >= 75000) {
                System.out.printf(
                        "ID: %s | Name: %s | Department: %s | Salary: %.2f%n",
                        employee.getId(),
                        employee.getName(),
                        employee.getDepartment(),
                        employee.getSalary()
                );
            }
        };

        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee("101", "Karan", "IT", 80000));
        employees.add(new Employee("102", "Rahul", "HR", 55000));
        employees.add(new Employee("103", "Priya", "IT", 95000));
        employees.add(new Employee("104", "Aman", "Finance", 70000));
        employees.add(new Employee("105", "Neha", "IT", 60000));

        processEmployees(employees, printEmployee);

        processEmployees(employees, giveRaise);

        processEmployees(employees, printITEmployees);

        processEmployees(employees, printHighSalaryEmployees);
    }

    public static void processEmployees(List<Employee> employees ,
                                        EmployeeProcessor processor) {
        for (Employee employee : employees) {
            processor.process(employee);
        }
    }
}
