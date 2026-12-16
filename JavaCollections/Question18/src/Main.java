import java.util.Comparator;
import java.util.TreeMap;

public class Main {

    public static void main(String[] args) {

        Comparator<Employee> c1 = Comparator.comparing(Employee::getAge)
                .thenComparing(Employee::getId);
        Comparator<Employee> c2 = Comparator.comparing(Employee::getAge);

        Employee e1 = new Employee(101,"A",25);
        Employee e2 = new Employee(102,"B",25);
        Employee e3 = new Employee(103,"C",30);

        TreeMap<Employee, String> map1 = new TreeMap<>(c2);
        map1.put(e1, "Engineer");
        map1.put(e2, "Manager");
        map1.put(e3, "Assistant");

        System.out.println(map1.size());
        map1.forEach((k,v) -> System.out.println(k + " " + v));

        TreeMap<Employee, String> map2 = new TreeMap<>(c1);
        map2.put(e1, "Engineer");
        map2.put(e2, "Manager");
        map2.put(e3, "Assistant");

        System.out.println(map2.size());
        map2.forEach((k,v) -> System.out.println(k + " " + v));
    }
}

class Employee {
    private final int id;
    private final String name;
    private final int age;


    public Employee(int id, String name, int age) {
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
        return "Employee{id=" + id + ", name='" + name + "', age=" + age + "}";
    }
}