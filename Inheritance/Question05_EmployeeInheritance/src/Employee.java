public class Employee {

    private String name;
    private double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public void displayInfo() {
        System.out.println("====== " + getClass().getSimpleName() + " ======");
        System.out.println("Name        : " + name);
        System.out.printf("Salary      : %.2f%n" , salary);
    }
}
