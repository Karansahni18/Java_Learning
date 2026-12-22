public class Main {

    public static void main(String[] args) {

        StringProcessor result1 =a -> a.toUpperCase();
        execute("Hello", (StringProcessor) result1);


        execute("Hello", (IntegerProcessor) s -> {
            return s.length();
        });



    }

    static void execute(String value, StringProcessor processor) {
        System.out.println("String result: " + processor.process(value));
    }

    static void execute(String value, IntegerProcessor processor) {
        System.out.println("Integer result: " + processor.process(value));
    }
}
@FunctionalInterface
interface StringProcessor {
    String process(String value);
}

@FunctionalInterface
interface IntegerProcessor {
    Integer process(String value);
}