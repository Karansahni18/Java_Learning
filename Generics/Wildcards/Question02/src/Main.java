public class Main {

    public static void main(String[] args) {

        Box<Animal> animalBox = new Box<>(new Animal());
        Box<Dog> dogBox = new Box<>(new Dog());
        Box<Cat> catBox = new Box<>(new Cat());

        Box<String> stringBox = new Box<>("Hello");
//        AnimalProcessor.processAnimals(stringBox);

        AnimalProcessor.processAnimals(animalBox);
        AnimalProcessor.processAnimals(dogBox);
        AnimalProcessor.processAnimals(catBox);

        Box<Cat> catBox1 = new Box<>(new Cat());

        Box<? extends Animal> box = catBox1;

//        Animal a = box.getValue();
//        Cat c =  box.getValue();
//        Dog d = box.getValue();
//
//        box.setValue(new Cat());
//        box.setValue(new Dog());

    }
}
