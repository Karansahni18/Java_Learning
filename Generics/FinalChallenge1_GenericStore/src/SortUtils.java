import java.util.Comparator;

public class SortUtils {

    public static Comparator<Product> getMultiProductComparator() {

        return Comparator.comparing(Product::getName).
                thenComparing(Comparator.comparing(Product::getPrice).
                reversed()).thenComparing(Product::getId);
    }
}
