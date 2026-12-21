import java.util.List;

public class StoreUtils {

    public static void printAnything(List<?> list) {

        if(list != null) {
            for(Object element : list) {
                System.out.println(element);
            }
        }
    }

    @SafeVarargs
    public static void addProducts(List<? super Product> destination,
                                  Product... products) {

        if(destination != null && products != null) {
            for(Product product : products) {
                destination.add(product);
            }
        }
    }

    public static <T> void copyProducts(List<? extends T> source,
                                        List<? super T> destination) {
        if(source != null && destination != null) {

            for(T item : source) {
                destination.add(item);
            }
        }
    }
}
