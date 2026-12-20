public class Main {

    public static void main(String[] args) {

        Zoo zoo = new Zoo();

        Zoo.Dog dog = zoo.new Dog();

        dog.display();
    }
}

class Animal {
    protected String type = "Animal";

    void eat() {
        System.out.println("Animal is eating");
    }
}
class Zoo {
    private String zooName = "City Zoo";

    class Dog extends Animal {

        void display() {

            System.out.println("Zoo: " + Zoo.this.zooName);
            System.out.println("Type: " + super.type);
            super.eat();
        }
    }
}
