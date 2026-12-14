public class Main {

    public static void main(String[] args) {

        Dog dog = new Dog("Tom");

        Cat cat = new Cat("Kitty");

        Bird bird = new Bird("Rio");

        dog.eat();
        cat.eat();
        bird.eat();
        System.out.println();
        dog.sleep();
        cat.sleep();
        bird.sleep();
        System.out.println();
        dog.makeSound();
        cat.makeSound();
        bird.makeSound();
    }
}
