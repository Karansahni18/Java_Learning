public class Employee {

    private String name;
    private double salary;

    public Employee(String name , double salary) {
        this.name = name;
        this.salary = salary;
    }

    public void displayInfo() {

        System.out.println("Name      : " + name);
        System.out.printf("Salary    : %.2f%n", salary);
    }

    public double calculateBonus() {
        return 0;
    }

    protected double getSalary() {
        return salary;
    }

    protected double calculatePercentageBonus(double percentage) {
        return salary * percentage;
    }
}
