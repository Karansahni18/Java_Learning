import java.util.List;

public class GenericMethods {

    public static <T> void print(T value) {
        System.out.println("Value: " + value);
        System.out.println("Type : " + value.getClass().getSimpleName());
    }

    public static <T> T getFirst(List<T> list) {

        return list.get(0);
    }

    public static <T extends Comparable<T>> T max(T a , T b) {

        return a.compareTo(b) > 0 ? a : b;
    }

    public static <T> void swap(List<T> list , int index1, int index2) {

        T temp = list.get(index1);

        list.set(index1, list.get(index2));
        list.set(index2, temp);
    }
}
