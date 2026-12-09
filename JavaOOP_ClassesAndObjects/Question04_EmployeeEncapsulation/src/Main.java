public class Main {

    public static void main(String[] args) {

        Employee employee = new Employee();
        employee.setName("Karan");
        employee.setAge(22);
        employee.setSalary(50000);

        employee.displayEmployee();

        employee.setAge(-10);

        employee.setSalary(-500);

        employee.setName("");
        employee.displayEmployee();
    }
}
