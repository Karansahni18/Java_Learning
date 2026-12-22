public class Main {

    public static void main(String[] args) {

        Integer length = process("Java", s -> s.length());
        System.out.println("1. Length: " + length);

        String formatted = process(100, n -> "Number: " + n);
        System.out.println("2. Formatted: " + formatted);

        String upper = process("karan", s -> s.toUpperCase());
        System.out.println("3. Uppercase: " + upper);
    }
    static <T, R> R process(T value, Transformer<T, R> transformer) {

        return transformer.transform(value);
    }
}
@FunctionalInterface
interface Transformer<T, R> {
    R transform(T value);
}