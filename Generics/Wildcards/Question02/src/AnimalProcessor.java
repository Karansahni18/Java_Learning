public class AnimalProcessor {

    public static void processAnimals(Box<? extends Animal> box) {

        Animal animal = box.getValue();
        animal.eat();
        System.out.println("Type = " + animal.getClass().getSimpleName());

    }
}
