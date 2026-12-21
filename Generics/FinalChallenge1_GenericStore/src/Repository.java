import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Repository <T extends Entity> {

    private final List<T> items = new ArrayList<>();

    public void add(T item) {

        if(item != null) {
            items.add(item);
        }
    }

    public List<T> getAll() {

        return Collections.unmodifiableList(items);
    }

    public T findById(String id) {
        if(id == null) {
            return null;
        }

        for(T item : items) {
            if(id.equals(item.getId())) {
                return item;
            }
        }

        return null;
    }

    public boolean removeById(String id) {

        if(id == null) {
            return false;
        }

        return items.removeIf(item -> id.equals(item.getId()));
    }

    public int size() {
        return items.size();
    }
}
