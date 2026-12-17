import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Flyable duck = new Duck();
        Swimmable duck2 = new Duck();

        Flyable airplane = new Airplane();

        List<Flyable> flyables = new ArrayList<>();

        flyables.add(new Duck());
        flyables.add(new Airplane());

        for(Flyable flyable : flyables) {
            flyable.fly();
        }
    }
}
