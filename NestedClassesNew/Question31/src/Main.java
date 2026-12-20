public class Main {

    public static void main(String[] args) {

        Zoo zoo = new Zoo();

        Zoo.Dog dog = zoo.new Dog();

        dog.sound();
    }
}

class Animal {

    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Zoo {

    class Dog extends Animal {

        @Override
        void sound() {
            System.out.println("Dog barks");
            super.sound();
        }
    }
}