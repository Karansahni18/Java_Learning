public class Main {

    public static void main(String[] args) {

        Dog dog = new Dog();
        dog.setName("Bruno");
        dog.setAge(4);

        Cat cat = new Cat();
        cat.setName("Kitty");
        cat.setAge(2);

        dog.eat();
        dog.sleep();
        dog.bark();

        System.out.println();

        cat.eat();
        cat.sleep();
        cat.meow();

        System.out.println();

        dog.displayInfo();

        System.out.println();

        cat.displayInfo();
    }
}