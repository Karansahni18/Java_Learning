import java.util.function.Predicate;

public class Main {

    public static void main(String[] args) {

        Predicate<Employee> ageCheck = a -> a.getAge() >= 21;
        Predicate<Employee> salaryCheck = s -> s.getSalary() >= 50000;
        Predicate<Employee> experienceCheck = e -> e.getExperience() >= 2;

        Predicate<Employee> eligibleEmployee1 = ageCheck.and(salaryCheck).
                and(experienceCheck);


        Predicate<Employee> highSalary =
                e -> e.getSalary() >= 100000;

        Predicate<Employee> seniorExperience =
                e -> e.getExperience() >= 5;

        Predicate<Employee> eligibleEmployee2 =
                highSalary.or(seniorExperience);

        Predicate<Employee> finalEligibility = eligibleEmployee2.
                and(eligibleEmployee1);

        Predicate<Employee> notEligible = finalEligibility.negate();

        Employee[] employees = {
                new Employee("Alice", 25, 120000, 6),
                new Employee("Bob", 20, 60000, 3),
                new Employee("Charlie", 30, 55000, 2),
                new Employee("Diana", 22, 52000, 5)
        };

        System.out.println("=== Eligible Employees ===");
        for (Employee emp : employees) {
            if (finalEligibility.test(emp)) {
                System.out.println("PASSED: " + emp);
            }
        }

        System.out.println("\n=== Non-Eligible Employees (Using negate()) ===");
        for (Employee emp : employees) {
            if (notEligible.test(emp)) {
                System.out.println("FAILED: " + emp);
            }
        }
    }
}
class Employee {
    private String name;
    private int age;
    private double salary;
    private int experience;

    public Employee(String name, int age, double salary, int experience) {
        this.name = name;
        this.age = age;
        this.salary = salary;
        this.experience = experience;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getSalary() {
        return salary;
    }

    public int getExperience() {
        return experience;
    }

    @Override
    public String toString() {
        return String.format("%s (Age: %d, Salary: $%.2f, Exp: %d yrs)",
                name, age, salary, experience);
    }
}