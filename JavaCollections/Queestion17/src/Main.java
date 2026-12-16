import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

public class Main {

    public static void main(String[] args) {

        NavigableMap<Integer, String> employees = new TreeMap<>();

        employees.put(40000, "A");
        employees.put(45000, "B");
        employees.put(50000, "C");
        employees.put(55000, "D");
        employees.put(60000, "E");
        employees.put(65000, "F");
        employees.put(70000, "G");

        findEmployees(employees, 52000);
    }

    public static void findEmployees(NavigableMap<Integer, String> employees,
                                     int targetSalary) {

        Map.Entry<Integer, String> floor =
                employees.floorEntry(targetSalary);

        if (floor == null) {
            System.out.println("Floor: None");
        } else {
            System.out.println(
                    "Floor: " + floor.getKey() + " -> " + floor.getValue()
            );
        }

        Map.Entry<Integer, String> ceiling =
                employees.ceilingEntry(targetSalary);

        if (ceiling == null) {
            System.out.println("Ceiling: None");
        } else {
            System.out.println(
                    "Ceiling: " + ceiling.getKey() + " -> " + ceiling.getValue()
            );
        }

        System.out.println("Range: " + employees.subMap(targetSalary, true,
                targetSalary + 15000, true));

        System.out.println("\nRange:");
        Map<Integer, String> rangeMap = employees.subMap(targetSalary, true, targetSalary + 15000, true);
        if (rangeMap.isEmpty()) {
            System.out.println("None");
        } else {
            for (Map.Entry<Integer, String> entry : rangeMap.entrySet()) {
                System.out.println(entry.getKey() + " -> " + entry.getValue());
            }
        }
    }

}

class Employee {

    private int salary;

    public Employee(int salary) {
        this.salary = salary;
    }

    public int getSalary() {
        return salary;
    }
}