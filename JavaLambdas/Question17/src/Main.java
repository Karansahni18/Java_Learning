import java.util.function.IntFunction;
import java.util.function.IntPredicate;
import java.util.function.IntToDoubleFunction;
import java.util.function.ToIntFunction;

public class Main {

    public static void main(String[] args) {

        Employee emp = new Employee("Alice", 60000);
        IntPredicate validator = e -> e >= 50000;
        ToIntFunction<Employee> extractor = Employee::getSalary;
        IntToDoubleFunction bonusCalculator = salary ->
                salary * 0.10;
        IntFunction<String> salaryFormatter = salary -> "Salary: " + salary;

        int primitiveSalary= extractor.applyAsInt(emp);
        System.out.println("Valid? " + validator.test(primitiveSalary));
        System.out.println("Bonus: " + bonusCalculator.applyAsDouble(primitiveSalary));
        System.out.println(salaryFormatter.apply(primitiveSalary));

    }
}
class Employee {
    private String name;
    private int salary;

    public Employee(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public int getSalary() {
        return salary;
    }
}