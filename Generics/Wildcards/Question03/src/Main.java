import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Dog> dogs = new ArrayList<>();
        List<Animal> animals = new ArrayList<>();
        List<Object> objects = new ArrayList<>();
        List<Cat> cats = new ArrayList<>();

        AnimalShelter.addDogs(dogs);
        AnimalShelter.addDogs(animals);
        AnimalShelter.addDogs(objects);
//        AnimalShelter.addDogs(cats);


        System.out.println("Dogs list:");
        for (Dog dog : dogs) {
            System.out.println(dog);
        }

        System.out.println("Animals list:");
        for (Animal animal : animals) {
            System.out.println(animal);
        }

        System.out.println("Objects list:");
        for (Object object : objects) {
            System.out.println(object);
        }

//        List<? extends Animal> producer = dogs;
//        List<? super Dog> consumer = animals;
    }
}
