import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

public class Repository <T extends Entity>{

    private List<T> items = new ArrayList<>();


    public int size() {
        return items.size();
    }

    public void add(T entity){
        items.add(entity);
    }

    public List<T> getAll() {
        return Collections.unmodifiableList(items);
    }

    public T findById(String id) {

        for(T item : items) {

            if(item.getId().equalsIgnoreCase(id)) {
                return item;
            }
        }

        return null;
    }

    public boolean removeById(String id) {

        ListIterator<T> iterator = items.listIterator();
        while (iterator.hasNext()) {
            T item = iterator.next();
            if(item.getId().equalsIgnoreCase(id)) {
                iterator.remove();
                return true;
            }
        }
        return false;
    }
}
