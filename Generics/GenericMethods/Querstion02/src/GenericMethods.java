public class GenericMethods {

    public static <T, U> void printPair(T first, U second) {

        System.out.println("First: " + first);
        System.out.println("First Type: " + first.getClass().getSimpleName());
        System.out.println("Second: " + second);
        System.out.println("Second Type: " + second.getClass().getSimpleName());
    }

    public static <T,U> T getFirst(T first, U second) {

        return first;
    }

    public static <T,U> U getSecond(T first, U second) {
        return second;
    }
}
