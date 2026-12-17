interface Flyable {

    void fly();

    default void land() {
        System.out.println("Landing...");
    }

    default void prepare() {
        System.out.println("Preparing to land...");
    }
}

interface Swimmable {

    void swim();

    default void dive() {
        System.out.println("Diving...");
    }

    default void prepare() {
        System.out.println("Preparing to dive...");
    }
}

interface DuckLike extends Flyable , Swimmable {

    void quack();

    @Override
    default void prepare() {
        Swimmable.super.prepare();
    }
}

public class Duck implements DuckLike{

    @Override
    public void quack() {
        System.out.println("quack quack...");
    }

    @Override
    public void fly() {
        System.out.println("duck flying...");
    }

    @Override
    public void swim() {
        System.out.println("flap flap...");
    }
}


