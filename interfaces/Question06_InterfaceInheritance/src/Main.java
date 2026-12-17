import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Duck duck = new Duck();
        duck.fly();
        duck.swim();
        duck.quack();
        duck.land();
        duck.dive();
        duck.prepare();

        List<Flyable> flyables = new ArrayList<>();
        flyables.add(duck);
        for (Flyable flyable : flyables) {
            flyable.prepare();
        }

        List<Swimmable> swimmables = new ArrayList<>();
        swimmables.add(duck);
        for (Swimmable swimmable : swimmables) {
            swimmable.prepare();
        }
    }
}
