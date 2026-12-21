import java.util.List;

public class AnimalShelter {

    public static void addDogs(List<? super Dog> animals) {

        animals.add(new Dog());

//        Dog dog = animals.get(0);
        Object obj = animals.get(0);
    }
}
