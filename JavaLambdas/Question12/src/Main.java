import java.util.function.Function;

public class Main {

    public static void main(String[] args) {

        Function<Integer, Integer> calculator = Factory.create(5);

        System.out.println(calculator.apply(3));
    }
}

class Factory {

    static Function<Integer, Integer> create(int base) {

        int multiplier = 10;

        return input -> (input * multiplier) + base;
    }
}