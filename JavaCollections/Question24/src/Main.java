import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        Map<Integer, String> employees = new HashMap<>();
        employees.put(101, "Karan");
        employees.put(102, "Rahul");
        employees.put(103, "Priya");
        employees.put(104, "Amit");
        employees.put(105, "Neha");

        Iterator<Map.Entry<Integer,String>> iterator = employees.entrySet().iterator();

//        employees.put(106, "Amita");
//        employees.put(107, "Nehaa");

        while (iterator.hasNext()) {
            Map.Entry<Integer, String> entry = iterator.next();
            String name = entry.getValue();

            if(name.startsWith("A")) {
                iterator.remove();
            } else {
                entry.setValue(name.toUpperCase());
            }
        }

        System.out.println(employees);
        employees.forEach((k,v) -> System.out.println(k + " -> " + v));
    }
}
