public class Main {

    public static void main(String[] args) {

        Transformer<String,String> result1 = (String s) -> s.toUpperCase();
        Transformer<Integer,Integer> result2 = (var a) -> a * a;
        Transformer<String, Integer> result3 = s -> s.length();
        Transformer<Integer,Integer> result4 = a -> {
            int result = a * a * a;
            return result;
        };

        System.out.println(transform("java lambda",result1));
        System.out.println(transform(25,result2));
        System.out.println(transform("Hello",result3));
        System.out.println(transform(25,result4));


    }

    public static <T,R> R transform(T value, Transformer<T,R> transformer) {

        return transformer.transform(value);
    }
}

@FunctionalInterface
interface Transformer<T,R> {
    R transform(T value);
}