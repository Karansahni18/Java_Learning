public class Main {

    public static void main(String[] args) {

        processString("  karan sahni  ", (a) -> a.trim().toUpperCase(),
                (a) -> !a.trim().isBlank());

        processString("", (a) -> a.trim().toUpperCase(),
                (a) -> !a.trim().isBlank());

        processString("java lambda", (a) -> a.substring(0, 1).toUpperCase()
                        + a.substring(1, 4)
                        + " "
                        + a.substring(5, 6).toUpperCase()
                        + a.substring(6),
                (a) -> !a.trim().isBlank());
    }

    public static void processString(String value, StringProcessor processor,
                                     StringValidator validator) {

        if(validator.validate(value)) {
//            processor.process(value);
            System.out.println(processor.process(value));
        } else {
            System.out.println("Invalid input");
        }
    }
}
@FunctionalInterface
interface StringProcessor {
    String process(String value);
}

@FunctionalInterface
interface StringValidator {
    boolean validate(String value);
}