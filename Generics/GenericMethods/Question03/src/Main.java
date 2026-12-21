public class Main {

    public static void main(String[] args) {

        printNumberInfo(100);
        printNumberInfo(99.99);
        printNumberInfo(500L);

        System.out.println(max(10, 50));
        System.out.println(max("Apple", "Banana"));

        System.out.println(add(10, 20));
        System.out.println(add(10.5, 20.5));

        System.out.println(add(10, 20.5));

//         printNumberInfo("Hello");
//         add("Hello", "World");

    }

    public static <T extends Number> void printNumberInfo(T value) {

        System.out.println(value);
        System.out.println(value.intValue());
        System.out.println(value.doubleValue());
    }

    public static <T extends Comparable<T>> T max(T a, T b) {

        return a.compareTo(b) > 0 ? a : b;
    }

    public static <T extends Number> double add(T a, T b) {

        return a.doubleValue() + b.doubleValue();
    }
}
