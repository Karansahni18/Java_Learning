import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {


        Box<String> box1 = new Box<>("Hello");
        Box<Integer> box2 = new Box<>(100);
        Box<Book> box3 = new Box<>(new Book("The Alchemist" ,
                "Paulo Coelho"));
        Box<Product> box4 = new Box<>(new Product("Iphone" ,
                79999.00));

        Box<Employee> box5 = new Box<>(new Employee("Karan" ,
                50000));

//        BoxInspector.inspect(box1);
//        BoxInspector.inspect(box2);
//        BoxInspector.inspect(box3);
//        BoxInspector.inspect(box4);
//        BoxInspector.inspect(box5);

        List<Box<?>> boxes = new ArrayList<>();
        boxes.add(box1);
        boxes.add(box2);
        boxes.add(box3);
        boxes.add(box4);
        boxes.add(box5);

        for(Box<?> box : boxes) {
            BoxInspector.inspect(box);
        }

        printValue(box1);
        printValue(box4);
    }

    public static void printValue(Box<?> box) {

        Object value = box.getValue();

        System.out.println("Value: " + value);
        System.out.println(
                "Type: " +
                        (value == null ? "null" : value.getClass().getName())
        );
    }
}
