public class Main {

    public static void main(String[] args) {

        String result1 = process(
                "  karan sahni  ", s-> !s.isBlank(),
                s-> s.trim().toUpperCase()
        );
        System.out.println(result1);

        Integer result2 = process(25, a -> a > 0,
                a -> a * a);
        System.out.println(result2);

        String result3 = process(21, a -> a > 0 ,
                (a) -> "Age: " + String.valueOf(a));
        System.out.println(result3);
    }

    public static <T,R> R process(T value, Validator<T> validator,
                                  Transformer<T,R> transformer) {

        if(validator.validate(value)) {
            return transformer.transform(value);
        } else {
            return null;
        }
    }
}
@FunctionalInterface
interface Transformer<T, R> {
    R transform(T value);
}

@FunctionalInterface
interface Validator<T> {
    boolean validate(T value);
}