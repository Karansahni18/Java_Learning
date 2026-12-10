public class Employee {

    private String name;
    private static int employeeCount;

    public Employee(String name) {
        this.name = name;
        employeeCount++;
    }

    public static int getEmployeeCount() {
        return employeeCount;
    }

    public void displayEmployee() {
        System.out.println("Employee : " + name);
    }
}
