public class Main {

    public static void main(String[] args) {

        AnimalBox<Animal> animalBox = new AnimalBox<>(new Animal());

        AnimalBox<Dog> dogBox = new AnimalBox<>(new Dog());

        AnimalBox<Cat> catBox = new AnimalBox<>(new Cat());

        animalBox.makeAnimalEat();
        dogBox.makeAnimalEat();
        catBox.makeAnimalEat();

        Dog dog = new Dog();
        dog.bark();

//        AnimalBox<String> stringBox = new AnimalBox<>("Hello");
    }
}
