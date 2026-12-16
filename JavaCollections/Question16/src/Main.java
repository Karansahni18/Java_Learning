import java.util.LinkedHashMap;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        LRUCache<Integer, String> cache = new LRUCache<>(3);

        cache.put(1, "A");
        cache.put(2, "B");
        cache.put(3, "C");

        System.out.println(cache.entrySet());

        cache.get(1);

        System.out.println(cache.entrySet());

        cache.put(4, "D");

        System.out.println(cache.entrySet());

    }
}
class LRUCache<K, V> extends LinkedHashMap<K,V> {

    private final int capacity;

    public LRUCache(int capacity) {
        super(capacity, 0.75F, true);
        this.capacity = capacity;
    }

    @Override
    public V get(Object key) {
        return super.get(key);
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
        return size() > capacity;
    }
}