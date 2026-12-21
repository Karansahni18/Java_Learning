import java.util.List;

public class GenericMethods {

    public static void printList(List<?> list) {

        for(Object o : list) {
            System.out.println(o);
        }
        System.out.println();
    }

    public static <T> void copy( List<T> source, List<T> destination) {

        for(T t : source) {
            destination.add(t);
        }
    }

    public static <T> void copyFlexible(
            List<? extends T> source,
            List<? super T> destination) {

        for(T t : source) {
            destination.add(t);
        }
    }
}
