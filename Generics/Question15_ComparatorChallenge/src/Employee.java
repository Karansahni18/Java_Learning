import java.util.Random;

public class Employee implements Comparable<Employee>{

    private static int EMPLOYEE_ID = 1000;
    private static Random random = new Random();
    private String name;
    private int salary;
    private String department;

    @Override
    public int compareTo(Employee o) {
        return this.name.compareTo(o.name);
    }

    public Employee(String name, int salary, String department) {
        this.name = name;
        this.salary = salary;
        this.department = department;
        EMPLOYEE_ID++;
    }

    public Employee(String name) {

        this.name = name;
        EMPLOYEE_ID++;
        this.salary = random.nextInt(20000 , 80001);
    }

    @Override
    public String toString() {
        return "Name : " + this.name + ", Salary : " + this.salary +
                ", Department : " + this.department;
    }

    public String getName() {
        return name;
    }

    public int getSalary() {
        return salary;
    }

    public String getDepartment() {
        return department;
    }

    //    @Override
//    public int compareTo(Employee o) {
//        return Integer.valueOf(this.salary).compareTo(Integer.valueOf(o.salary));
//    }
}
