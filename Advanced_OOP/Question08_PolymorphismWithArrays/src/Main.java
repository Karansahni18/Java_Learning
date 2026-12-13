public class Main {

    public static void main(String[] args) {

        Animal[] animals = new Animal[] {
                new Dog(),
                new Cat(),
                new Cow(),
                new Dog(),
                new Cat()
        };

        for (Animal animal : animals) {

            animal.makeSound();

            System.out.println();
        }
    }
}