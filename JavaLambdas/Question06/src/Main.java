public class Main {

    public static void main(String[] args) {

        AdvancedProcessor<String> result1 = s -> s.toUpperCase();
        AdvancedProcessor<Integer> result2 = a -> a * a;
        AdvancedProcessor<String> result3 = s -> s.substring(0,1).toUpperCase()
                + s.substring(1);

        execute("karan", result1);
        execute(10, result2);
        execute("java", result3);
    }

    public static <T> T execute(
            T value, AdvancedProcessor<T> processor) {

        T result = processor.process(value);
        processor.log(result);
        return result;
    }
}

@FunctionalInterface
interface Processor<T> {
    T process(T value);

    default void log(T value) {
        System.out.println("Processed: " + value);
    }
}

@FunctionalInterface
interface AdvancedProcessor<T> extends Processor<T> {
}