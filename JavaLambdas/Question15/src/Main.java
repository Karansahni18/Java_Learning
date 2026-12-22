import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;

public class Main {

    public static void main(String[] args) {

        Supplier<Employee> f1 = Employee::new;
        System.out.println(f1.get());

        Function<String, Employee> f2 = Employee::new;
        System.out.println(f2.apply("Karan"));

        BiFunction<String,Integer,Employee> f3 = Employee::new;
        System.out.println(f3.apply("Karan",22));
    }
}

class Employee {

    private String name;
    private int age;

    Employee() {
        this.name = "Unknown";
        this.age = 0;
    }

    Employee(String name) {
        this.name = name;
        this.age = 0;
    }

    Employee(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return name + " - " + age;
    }
}