import java.util.List;

public class AnimalProcessor {

    public static void printAnimals(List<? extends Animal> animals) {

        for(Animal animal : animals) {
            System.out.println(animal);
        }
    }

    public static void addDogs(List<? super Dog> animals) {

        animals.add(new Dog("Bruno"));
        animals.add(new Dog("Max"));
        animals.add(new Dog("Rocky"));

//        animals.add(new Cat("Luna"));
//        animals.add(new Cat("Milo"));
    }

    public static void copyAnimals(List<? extends Animal> source ,
                                   List<? super Animal> destination) {

        for(Animal animal : source) {
            destination.add(animal);
        }
    }
}
