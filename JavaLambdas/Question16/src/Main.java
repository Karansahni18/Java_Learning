import java.util.function.*;

public class Main {

    public static void main(String[] args) {

        Employee emp1 = new Employee("K" , 30000, 21);
        Employee emp2 = new Employee("M" , 60000, 18);
        Employee emp3 = new Employee("S" , 90000, 24);

        BiPredicate<Integer,Integer> f1 = (a,b) -> a >=
                50000 && b >= 21;
        System.out.println();

        Supplier<Employee> creator = () -> new Employee("Default User", 55000, 25);
        Predicate<Employee> validator = e -> e.getSalary() >= 50000 && e.getAge() >= 21;
        Function<Employee, Double> transformer = e -> e.getSalary() * 1.10;
        Consumer<Employee> action = e -> System.out.println(e.getName() + " earns " + (e.getSalary() * 1.10));

        Employee emp = creator.get();
        processEmployee(emp, validator, transformer, action);

        BiConsumer<Employee, Double> action1 =
                (e, salary) ->
                        System.out.println(
                                e.getName() + " earns " + salary
                        );
        System.out.println(action1);
    }

    public static void processEmployee(Employee emp, Predicate<Employee> validator,
                                       Function<Employee, Double> transformer,
                                       Consumer<Employee> action) {

        if(validator.test(emp)) {
            double finalSalary = transformer.apply(emp);
            action.accept(emp);
        }
    }
}

class Employee {
    private String name;
    private int salary;
    private int age;

    public Employee(String name, int salary, int age) {
        this.name = name;
        this.salary = salary;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getSalary() {
        return salary;
    }

    public int getAge() {
        return age;
    }
}
