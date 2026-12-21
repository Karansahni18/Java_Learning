import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // -------------------------
        // Test 1: Dog → Animal
        // -------------------------

        List<Dog> dogs = new ArrayList<>();

        dogs.add(new Dog("Bruno"));
        dogs.add(new Dog("Max"));
        dogs.add(new Dog("Rocky"));

        List<Animal> animals = new ArrayList<>();

        animals.add(new Animal("Charlie"));

        ListUtils.copyFlexible(dogs, animals);

        System.out.println("Animals after copying Dogs:");
        ListUtils.printList(animals);


        // -------------------------
        // Test 2: Dog → Object
        // -------------------------

        List<Object> objects = new ArrayList<>();

        objects.add("Hello");
        objects.add(100);

        ListUtils.copyFlexible(dogs, objects);

        System.out.println("\nObjects after copying Dogs:");
        ListUtils.printList(objects);


        // -------------------------
        // Test 3: Add Dogs to Animal list
        // -------------------------

        List<Animal> animalList = new ArrayList<>();

        animalList.add(new Animal("Charlie"));

        ListUtils.addItems(
                animalList,
                new Dog("Bruno"),
                new Dog("Max"),
                new Dog("Rocky")
        );

        System.out.println("\nAnimal list after adding Dogs:");
        ListUtils.printList(animalList);


        // -------------------------
        // Test 4: Invalid cases
        // -------------------------

        List<Cat> cats = new ArrayList<>();

        // Should NOT compile:
        // ListUtils.copyFlexible(dogs, cats);

        // Should NOT compile:
        // ListUtils.addItems(
        //         cats,
        //         new Dog("Bruno"),
        //         new Dog("Max"),
        //         new Dog("Rocky")
        // );
    }
}

//import java.util.ArrayList;
//import java.util.List;
//
//public class Main {
//
//    public static void main(String[] args) {
//
//        // String list
//        List<String> names = new ArrayList<>();
//
//        names.add("Karan");
//        names.add("Ayush");
//        names.add("Hardik");
//
//        System.out.println("Names:");
//        System.out.println("First: " + ListUtils.getFirst(names));
//        System.out.println("Last: " + ListUtils.getLast(names));
//
//        System.out.println("All names:");
//        ListUtils.printList(names);
//
//
//        // Integer list
//        List<Integer> numbers = new ArrayList<>();
//
//        numbers.add(10);
//        numbers.add(20);
//        numbers.add(30);
//
//        System.out.println("\nNumbers:");
//        System.out.println("First: " + ListUtils.getFirst(numbers));
//        System.out.println("Last: " + ListUtils.getLast(numbers));
//
//        System.out.println("All numbers:");
//        ListUtils.printList(numbers);
//
//
//        // Dog list
//        List<Dog> dogs = new ArrayList<>();
//
//        dogs.add(new Dog("Bruno"));
//        dogs.add(new Dog("Max"));
//        dogs.add(new Dog("Rocky"));
//
//        System.out.println("\nDogs:");
//        System.out.println("First: " + ListUtils.getFirst(dogs));
//        System.out.println("Last: " + ListUtils.getLast(dogs));
//
//        System.out.println("All dogs:");
//        ListUtils.printList(dogs);
//    }
//}