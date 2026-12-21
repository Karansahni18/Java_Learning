public class Main {

    public static void main(String[] args) {

        AnimalProcessor<Dog> dogBox = new AnimalProcessor<>(new Dog());
        AnimalProcessor<Cat> catBox = new AnimalProcessor<>(new Cat());

        dogBox.process();
        catBox.process();

//

    }
}

class Vehicle {

}