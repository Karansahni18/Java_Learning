interface Flyable {
    void fly();
}

interface Swimmable {
    void swim();
}

public class Duck implements Flyable, Swimmable {
    @Override
    public void fly() {
        System.out.println(getClass().getSimpleName() + " is flying");
    }

    @Override
    public void swim() {
        System.out.println(getClass().getSimpleName() + " is swimming");
    }
}

class Airplane implements Flyable {
    @Override
    public void fly() {
        System.out.println(getClass().getSimpleName() + " is flying");
    }
}
