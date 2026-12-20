public class Main {

    public static void main(String[] args) {

        Zoo zoo = new Zoo();

        Zoo.Dog dog = zoo.new Dog();
        dog.display();
    }
}

class Animal {

    String name = "Animal";

    void eat() {
        System.out.println("Animal is eating");
    }
}

class Zoo {

    class Dog extends Animal {

        void display() {
            System.out.println(name);
            super.eat();
        }
    }
}