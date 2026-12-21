import java.util.List;
import java.util.function.Predicate;

public class ListUtils {

    public static <T> T findFirst(List<T>list ,
                                  Predicate<? super T> condition) {

        for(T item : list) {

            if(condition.test(item)) {
                return item;
            }
        }

        return null;
    }
}
