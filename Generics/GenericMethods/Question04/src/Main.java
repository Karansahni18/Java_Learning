import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // =========================
        // 1. Create objects
        // =========================

        Dog dog1 = new Dog("Bruno");
        Dog dog2 = new Dog("Max");

        Cat cat1 = new Cat("Luna");
        Cat cat2 = new Cat("Milo");

        Animal animal1 = new Animal("Charlie");
        Animal animal2 = new Animal("Rocky");


        // =========================
        // 2. Lists
        // =========================

        List<Dog> dogs = new ArrayList<>();
        dogs.add(dog1);
        dogs.add(dog2);

        List<Cat> cats = new ArrayList<>();
        cats.add(cat1);
        cats.add(cat2);

        List<Animal> animals = new ArrayList<>();
        animals.add(animal1);
        animals.add(animal2);

        List<Object> objects = new ArrayList<>();


        // =========================
        // 3. getFirst()
        // =========================

        Dog firstDog = GenericMethods.getFirst(dogs);
        Cat firstCat = GenericMethods.getFirst(cats);
        Animal firstAnimal = GenericMethods.getFirst(animals);

        System.out.println("First Dog: " + firstDog);
        System.out.println("First Cat: " + firstCat);
        System.out.println("First Animal: " + firstAnimal);


        // =========================
        // 4. max()
        // =========================

        System.out.println("\nMax Integer: "
                + GenericMethods.max(10, 50));

        System.out.println("Max String: "
                + GenericMethods.max("Apple", "Banana"));


        // =========================
        // 5. createPair()
        // =========================

        Pair<String, Integer> pair1 =
                GenericMethods.createPair("Age", 23);

        Pair<String, Double> pair2 =
                GenericMethods.createPair("Price", 99.99);

        Pair<Dog, String> pair3 =
                GenericMethods.createPair(dog1, "Bruno's information");

        System.out.println("\nPair 1: " + pair1);
        System.out.println("Pair 2: " + pair2);
        System.out.println("Pair 3: " + pair3);


        // =========================
        // 6. copyFlexible()
        // =========================

        GenericMethods.copyFlexible(dogs, animals);

        System.out.println("\nAnimals after copying Dogs:");
        for (Animal animal : animals) {
            System.out.println(animal);
        }

        GenericMethods.copyFlexible(cats, objects);

        System.out.println("\nObjects after copying Cats:");
        for (Object object : objects) {
            System.out.println(object);
        }


        // =========================
        // 7. Invalid examples
        // =========================

        // These should NOT compile:

        // GenericMethods.copyFlexible(animals, dogs);

        // GenericMethods.copyFlexible(dogs, cats);

        // GenericMethods.copyFlexible(cats, dogs);
    }
}