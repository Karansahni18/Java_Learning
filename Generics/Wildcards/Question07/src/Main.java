import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // =========================
        // Create Lists
        // =========================

        List<String> names = new ArrayList<>();
        List<Integer> numbers = new ArrayList<>();
        List<Dog> dogs = new ArrayList<>();
        List<Cat> cats = new ArrayList<>();
        List<Animal> animals = new ArrayList<>();
        List<Object> objects = new ArrayList<>();


        // =========================
        // Add values
        // =========================

        names.add("Karan");
        names.add("Ayush");
        names.add("Hardik");

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);

        dogs.add(new Dog("Bruno"));
        dogs.add(new Dog("Max"));
        dogs.add(new Dog("Rocky"));

        cats.add(new Cat("Luna"));
        cats.add(new Cat("Milo"));
        cats.add(new Cat("Bella"));

        animals.add(new Animal("Generic Animal"));
        animals.add(new Dog("Charlie"));
        animals.add(new Cat("Simba"));

        objects.add("Hello");
        objects.add(100);
        objects.add(new Dog("Oscar"));


        // =========================
        // 1. printAnything()
        // =========================

        System.out.println("=== printAnything ===");

        AnimalUtils.printAnything(names);
        AnimalUtils.printAnything(numbers);
        AnimalUtils.printAnything(dogs);
        AnimalUtils.printAnything(cats);


        // =========================
        // 2. printAnimals()
        // =========================

        System.out.println("=== printAnimals ===");

        AnimalUtils.printAnimals(dogs);
        AnimalUtils.printAnimals(cats);
        AnimalUtils.printAnimals(animals);


        // =========================
        // 3. addDogs()
        // =========================

        System.out.println("=== addDogs ===");

        AnimalUtils.addDogs(dogs);
        AnimalUtils.addDogs(animals);
        AnimalUtils.addDogs(objects);

        System.out.println("Dogs:");
        AnimalUtils.printAnything(dogs);

        System.out.println("Animals:");
        AnimalUtils.printAnything(animals);

        System.out.println("Objects:");
        AnimalUtils.printAnything(objects);


        // =========================
        // 4. copy()
        // =========================

        System.out.println("=== copy ===");

        AnimalUtils.copy(dogs, animals);
        AnimalUtils.copy(dogs, objects);

        AnimalUtils.copy(cats, animals);
        AnimalUtils.copy(cats, objects);

        AnimalUtils.copy(animals, objects);

        System.out.println("Animals after copying:");
        AnimalUtils.printAnything(animals);

        System.out.println("Objects after copying:");
        AnimalUtils.printAnything(objects);


        // =========================
        // 5. swapFirstTwo()
        // =========================

        System.out.println("=== Before swap ===");

        System.out.println("Names:");
        AnimalUtils.printAnything(names);

        System.out.println("Numbers:");
        AnimalUtils.printAnything(numbers);

        System.out.println("Dogs:");
        AnimalUtils.printAnything(dogs);

        System.out.println("Cats:");
        AnimalUtils.printAnything(cats);


        AnimalUtils.swapFirstTwo(names);
        AnimalUtils.swapFirstTwo(numbers);
        AnimalUtils.swapFirstTwo(dogs);
        AnimalUtils.swapFirstTwo(cats);


        System.out.println("=== After swap ===");

        System.out.println("Names:");
        AnimalUtils.printAnything(names);

        System.out.println("Numbers:");
        AnimalUtils.printAnything(numbers);

        System.out.println("Dogs:");
        AnimalUtils.printAnything(dogs);

        System.out.println("Cats:");
        AnimalUtils.printAnything(cats);


        // =========================
        // INVALID TESTS
        // Uncomment one at a time
        // =========================

//        AnimalUtils.printAnimals(objects);
//        AnimalUtils.printAnimals(names);
//
//        AnimalUtils.addDogs(cats);
//        AnimalUtils.addDogs(names);
//
//        AnimalUtils.copy(animals, dogs);
//        AnimalUtils.copy(dogs, cats);

    }
}