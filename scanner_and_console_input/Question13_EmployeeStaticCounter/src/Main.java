public class Main {

    public static void main(String[] args) {

        Employee employee1 = new Employee("Karan");
        Employee employee2 = new Employee("Rahul");
        Employee employee3 = new Employee("Ayush");

        employee1.displayEmployee();
        employee2.displayEmployee();
        employee3.displayEmployee();

        System.out.println();

        System.out.println("Total Employees : " + Employee.getEmployeeCount());
    }
}