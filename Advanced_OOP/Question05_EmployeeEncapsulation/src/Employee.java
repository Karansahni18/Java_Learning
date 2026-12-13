public class Employee {

    private String name;
    private double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary < 0 ? 0 : salary;
    }

    public void increaseSalary(double percentage) {

        if(percentage <= 0) {
            System.out.println("Invalid percentage.");
        } else if(percentage > 100) {
            System.out.println("Percentage cannot exceed 100.");
        } else {
            salary += salary * (percentage/100);
            System.out.printf("Salary increase by %.2f%%%n" , percentage);
        }
    }

    public void displayEmployee() {
        System.out.println("========== " + getClass().getSimpleName() + " ==========");
        System.out.println("Name   : " + name);
        System.out.printf("Salary : %.2f%n" , salary);
    }
}
