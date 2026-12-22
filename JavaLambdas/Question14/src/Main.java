import java.util.function.BiFunction;
import java.util.function.Function;

public class Main {

    public static void main(String[] args) {

        TextProcessor processor = new TextProcessor("Java: ");

        Function<String,String> bound = processor::addPrefix;
        System.out.println(bound.apply("Lambda"));


        BiFunction<TextProcessor,String,String> unbound = TextProcessor::addPrefix;
        System.out.println(unbound.apply(processor, "Lambda"));

        Function<String, String> reverse = TextProcessor::reverse;
        System.out.println(reverse.apply("Lambda"));
    }
}
class TextProcessor {

    private String prefix;

    TextProcessor(String prefix) {
        this.prefix = prefix;
    }

    String addPrefix(String text) {
        return prefix + text;
    }

    static String reverse(String text) {
        return new StringBuilder(text).reverse().toString();
    }
}