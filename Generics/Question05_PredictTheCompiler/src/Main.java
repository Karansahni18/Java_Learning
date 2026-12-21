public class Main {

    public static void main(String[] args) {

        Box<Animal> animalBox = new Box<>(new Animal());
        Box<Dog> dogBox = new Box<>(new Dog());
        Box<Cat> catBox = new Box<>(new Cat());

        BoxProcessor.printAnimal(animalBox);
//        BoxProcessor.printAnimal(dogBox);
//        BoxProcessor.printAnimal(catBox);

        Box<Animal> box = new Box<>(new Dog());
//        Box<Dog> box = new Box<>(new Animal());
        BoxProcessor.printAnimal(box);
    }
}

class BoxProcessor {

    public static void printAnimal(Box<Animal> box) {

        System.out.println(box.getData().toString());
        box.getData().eat();
        System.out.println(box.getData().getClass().getSimpleName());
    }
}
