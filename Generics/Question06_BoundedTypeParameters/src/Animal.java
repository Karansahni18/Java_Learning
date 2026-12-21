public class Animal {

    public void eat() {
        System.out.println(getClass().getSimpleName() + " eating");
    }
}

class Cat extends Animal {
    public void meow() {
        System.out.println("Cat meowing");
    }
}