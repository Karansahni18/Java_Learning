import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Animal animal1 = new Dog("Tom");
        animal1.eat();
        animal1.sleep();
        animal1.makeSound();
        System.out.println();

        Animal animal2 = new Cat("Kitty");
        animal2.eat();
        animal2.sleep();
        animal2.makeSound();
        System.out.println();

        Animal animal3 = new Bird("Rio");
        animal3.eat();
        animal3.sleep();
        animal3.makeSound();
        System.out.println();

        ArrayList<Animal> animals = new ArrayList<>();

        animals.add(animal1);
        animals.add(animal2);
        animals.add(animal3);

        System.out.println("-".repeat(30));
        runMethods(animals);

        System.out.println("-".repeat(30));
        makeAllAnimalsSound(animals);

        System.out.println("-".repeat(30));
        feedAllAnimals(animals);
        System.out.println("-".repeat(30));
        putAnimalsToSleep(animals);
    }

    public static void runMethods(List<Animal> animals) {

        for(Animal animal : animals) {

            animal.eat();
            animal.sleep();
            animal.makeSound();
            System.out.println();
        }
    }

    public static void makeAllAnimalsSound(List<Animal> animals) {

        for(Animal animal : animals) {
            animal.makeSound();
        }
    }

    public static void feedAllAnimals(List<Animal> animals) {

        for(Animal animal : animals) {
            animal.eat();
        }
    }

    public static void putAnimalsToSleep(List<Animal> animals) {

        for(Animal animal : animals) {
            animal.sleep();
        }
    }
}
