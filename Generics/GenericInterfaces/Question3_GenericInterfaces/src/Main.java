public class Main {

    public static void main(String[] args) {

        // String → Integer
        Converter<String, Integer> stringToInteger =
                new ConverterImpl<>(Integer::parseInt);

        System.out.println("String → Integer: "
                + stringToInteger.convert("100"));


        // String → Double
        Converter<String, Double> stringToDouble =
                new ConverterImpl<>(Double::parseDouble);

        System.out.println("String → Double: "
                + stringToDouble.convert("99.99"));


        // Integer → String
        Converter<Integer, String> integerToString =
                new ConverterImpl<>(String::valueOf);

        System.out.println("Integer → String: "
                + integerToString.convert(500));
    }
}