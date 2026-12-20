public class Main {

    public static void main(String[] args) {

        Animal animal = new Animal() {

            @Override
            void sound() {
                System.out.println("Dog says: woof!");
            }
        };

        animal.sound();
    }
}

class Animal {

    void sound() {
        System.out.println("Animal makes a sound");
    }
}