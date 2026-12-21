import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class Main {

    public static void main(String[] args) {

        // -------------------------
        // Strings
        // -------------------------

        List<String> names = new ArrayList<>();

        names.add("Ayush");
        names.add("Hardik");
        names.add("Karan");
        names.add("Rahul");

        Predicate<String> nameCondition =
                name -> name.equals("Karan");

        String name = ListUtils.findFirst(names, nameCondition);

        System.out.println("Found name: " + name);


        // -------------------------
        // Integers
        // -------------------------

        List<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(25);
        numbers.add(60);
        numbers.add(90);

        Predicate<Integer> numberCondition =
                number -> number > 50;

        Integer number = ListUtils.findFirst(numbers, numberCondition);

        System.out.println("First number > 50: " + number);


        // -------------------------
        // Dogs
        // -------------------------

        List<Dog> dogs = new ArrayList<>();

        dogs.add(new Dog("Bruno"));
        dogs.add(new Dog("Max"));
        dogs.add(new Dog("Rocky"));

        Predicate<Animal> dogCondition =
                animal -> animal.getName().equals("Max");

        Dog dog = ListUtils.findFirst(dogs, dogCondition);

        System.out.println("Found dog: " + dog);
    }
}