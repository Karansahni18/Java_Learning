import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Employee dev = new Developer("Karan" , 101);
        Employee manager = new Manager("Rahul" , 102);
        Employee designer = new Designer("Priya" , 103);

        dev.startWorkDay();
        System.out.println();
        manager.startWorkDay();
        System.out.println();
        designer.startWorkDay();
        System.out.println();
        System.out.println("-".repeat(30));

        ArrayList<Employee> employees = new ArrayList<>();
        employees.add(dev);
        employees.add(manager);
        employees.add(designer);

        for (Employee employee : employees) {
            employee.startWorkDay();
            System.out.println("-".repeat(30));

        }

        System.out.println("-".repeat(30));
        startCompanyDay(employees);

        System.out.println();
        printEmployeeInfo(employees);

    }

    public static void startCompanyDay(List<Employee> employees) {

        for(Employee employee : employees) {
            employee.startWorkDay();
            System.out.println("-".repeat(30));
        }
    }

    public static void printEmployeeInfo(List<Employee> employees) {

        for(Employee employee : employees) {
            employee.printEmployeeInfo();
            System.out.println("-".repeat(30));
        }
    }
}
