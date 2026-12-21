import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

//        List<String> names = new ArrayList<>();
//        List<Integer> numbers = new ArrayList<>();
//        List<Dog> dogs = new ArrayList<>();
//        List<Cat> cats = new ArrayList<>();

        List<String> names = new ArrayList<>();
        names.add("Karan");
        names.add("Ayush");
        names.add("Hardik");

        List<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);

        List<Dog> dogs = new ArrayList<>();
        dogs.add(new Dog("Bruno"));
        dogs.add(new Dog("Max"));
        dogs.add(new Dog("Rocky"));

        List<Cat> cats = new ArrayList<>();
        cats.add(new Cat("Luna"));
        cats.add(new Cat("Milo"));
        cats.add(new Cat("Bella"));

        GenericMethods.printList(names);
        GenericMethods.printList(numbers);
        GenericMethods.printList(dogs);
        GenericMethods.printList(cats);

        List<String> namesCopy = new ArrayList<>();
        List<Integer> numbersCopy = new ArrayList<>();

        GenericMethods.copy(names, namesCopy);
        GenericMethods.copy(numbers, numbersCopy);

        GenericMethods.printList(namesCopy);
        GenericMethods.printList(numbersCopy);
//        GenericMethods.copy(names, numbersCopy);

        List<Animal> animalCopy = new ArrayList<>();
        List<Object> objectCopy = new ArrayList<>();

        GenericMethods.copyFlexible(dogs, animalCopy);
        GenericMethods.copyFlexible(cats, animalCopy);

        GenericMethods.copyFlexible(dogs, objectCopy);
        GenericMethods.copyFlexible(cats, objectCopy);

//        GenericMethods.copyFlexible(animals, dogs);

        GenericMethods.printList(animalCopy);
        GenericMethods.printList(objectCopy);
    }
}
