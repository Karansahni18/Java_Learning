import java.util.List;

public class ListUtils {

    public static <T> T getFirst(List<T> list) {
        return list.get(0);
    }

    public static <T> T getLast(List<T> list) {

        return list.get(list.size() - 1);
    }

    public static void printList(List<?> list) {

        for(int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }
    }

    public static <T> void copyFlexible(List<? extends T> source ,
                                        List<? super T> destination) {

        for(int i = 0; i < source.size(); i++) {
            destination.add(source.get(i));
        }
    }

    public static <T> void addItems(List<? super T> list ,
                                    T item1,T item2 , T item3) {

        list.add(item1);
        list.add(item2);
        list.add(item3);
    }
}
