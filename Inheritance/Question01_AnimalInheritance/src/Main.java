public class Main {

    public static void main(String[] args) {

        Dog dog = new Dog();

        dog.setName("Bruno");
        dog.setAge(3);

        dog.eat();
        dog.sleep();
        dog.bark();

        dog.displayInfo();
    }
}