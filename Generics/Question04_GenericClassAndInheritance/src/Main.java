public class Main {

    public static void main(String[] args) {

        Box<Animal> animalBox = new Box<>(new Animal());

        Box<Dog> dogBox = new Box<>(new Dog());

//        Box<Dog> box = new Box<>(new Animal());
        Box<Animal> box1 = new Box<>(new Dog());

    }
}
