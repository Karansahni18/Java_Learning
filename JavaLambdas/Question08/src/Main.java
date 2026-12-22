import java.util.Objects;

public class Main {

    public static void main(String[] args) {

        Calculator add = (a,b) -> a.intValue() + b.intValue();
        Number result1 = add.calculate(10,20);
        System.out.println(result1);

        Calculator divider = (a,b) -> a.doubleValue() / b.doubleValue();
        Number result2 = divider.calculate(10,2);
        System.out.println(result2);

        Calculator maxFinder = (a,b) -> {
            var x = a.doubleValue();
            var y = b.doubleValue();
            return (x > y) ? x : y;
        };
        Number result3 = maxFinder.calculate(10.23,34.5);
        System.out.println(result3);

        StringOperation stringOperation = (a,b) -> {
            String valA = Objects.requireNonNull(a).trim().toUpperCase();
            String valB = Objects.requireNonNull(b).trim().toUpperCase();
            return valA + " " + valB;
        };
        String result4 = stringOperation.operate("  java "," lambda  ");
        System.out.println(result4);
    }
}

@FunctionalInterface
interface Calculator {
    Number calculate(Number a, Number b);
}

@FunctionalInterface
interface StringOperation {
    String operate(String a, String b);
}