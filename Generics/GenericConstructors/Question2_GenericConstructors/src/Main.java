public class Main {

    public static void main(String[] args) {

        Container<Integer> integerContainer =
                new Container<>("100", Integer::parseInt);

        Container<Double> doubleContainer =
                new Container<>("99.99", Double::parseDouble);

        Container<Long> longContainer =
                new Container<>("123456789", Long::parseLong);


        System.out.println("Integer: " + integerContainer.getValue());
        System.out.println("Double: " + doubleContainer.getValue());
        System.out.println("Long: " + longContainer.getValue());
    }
}