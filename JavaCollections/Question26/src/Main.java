import java.util.Comparator;
import java.util.TreeSet;

public class Main {

    public static void main(String[] args) {

        Employee e1 = new Employee(101, "Karan", 25);
        Employee e2 = new Employee(102, "Rahul", 25);
        Employee e3 = new Employee(103, "Priya", 30);

        TreeSet<Employee> treeSet = new TreeSet<Employee>(
                Comparator.comparingInt(Employee::getAge)
        );

        treeSet.add(e1);
        treeSet.add(e2);
        treeSet.add(e3);

        System.out.println("TreeSet 1 Size:"  + treeSet.size());
        treeSet.forEach(System.out::println);

        TreeSet<Employee> treeSet2 = new TreeSet<Employee>(
                Comparator.comparingInt(Employee::getAge).thenComparingInt(
                        Employee::getId
                )
        );

        treeSet2.add(e1);
        treeSet2.add(e2);
        treeSet2.add(e3);

        System.out.println("TreeSet 2 Size:"  + treeSet2.size());

        treeSet2.forEach(System.out::println);
    }
}

class Employee {

    private final int id;
    private final String name;
    private final int age;

    Employee(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return String.format("%-6s %-3d (ID: %d)", name, age, id);
    }
}