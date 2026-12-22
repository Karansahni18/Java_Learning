import java.util.function.Function;

public class Main {

    public static void main(String[] args) {

        Counter counter = new Counter();

        Function<Integer, Integer> calculator = counter.createCalculator(5);

        System.out.println("First run: " + calculator.apply(3));

        counter.changeBase(20);
        Counter.changeMultiplier(4);

        System.out.println("Second run: " + calculator.apply(3));
    }
}

class Counter {

    private int base = 10;
    private static int multiplier = 2;

    Function<Integer, Integer> createCalculator(int offset) {
        // your implementation
        return (input) -> (input * multiplier) + this.base + offset;
    }

    void changeBase(int newBase) {
        // your implementation
        this.base = newBase;
    }

    static void changeMultiplier(int newMultiplier) {
        // your implementation
        Counter.multiplier = newMultiplier;
    }
}