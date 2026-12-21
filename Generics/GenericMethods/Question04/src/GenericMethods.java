import java.util.List;

public class GenericMethods {

    public static <T> T getFirst(List<T> list) {

        return list.get(0);
    }

    public static <T extends Comparable<T>> T max(T a, T b) {

        return a.compareTo(b) > 0 ? a : b;
    }

    public static <T> void copyFlexible(
            List<? extends T> source,
            List<? super T> destination) {

        for(T t : source) {
            destination.add(t);
        }
    }

    public static <T, U> Pair<T,U> createPair(T first, U second) {

        return new Pair<>(first,second);

    }
}
