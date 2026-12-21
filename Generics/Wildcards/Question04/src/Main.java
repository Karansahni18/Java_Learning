import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Dog> dogs = new ArrayList<>();
        List<Animal> animals = new ArrayList<>();
        List<Object> objects = new ArrayList<>();
        List<Cat> cats = new ArrayList<>();

        AnimalProcessor.printAnimals(dogs);
        AnimalProcessor.printAnimals(animals);
        AnimalProcessor.printAnimals(cats);
//        AnimalProcessor.printAnimals(objects);

        AnimalProcessor.addDogs(dogs);
        AnimalProcessor.addDogs(animals);
        AnimalProcessor.addDogs(objects);
//        AnimalProcessor.addDogs(cats);

        AnimalProcessor.printAnimals(dogs);
        AnimalProcessor.printAnimals(animals);
        AnimalProcessor.printAnimals(cats);
//        AnimalProcessor.printAnimals(objects);

        System.out.println("After Copying");

        AnimalProcessor.copyAnimals(dogs , animals);
        AnimalProcessor.copyAnimals(cats , animals);
        AnimalProcessor.copyAnimals(dogs , objects);
        AnimalProcessor.copyAnimals(cats , objects);
//        AnimalProcessor.copyAnimals(animals, dogs);

//        AnimalProcessor.printAnimals(dogs);
        AnimalProcessor.printAnimals(animals);
        AnimalProcessor.printAnimals(cats);
//        AnimalProcessor.printAnimals(objects);

        List<String> strings = new ArrayList<>();
//        AnimalProcessor.printAnimals(strings);
    }
}
