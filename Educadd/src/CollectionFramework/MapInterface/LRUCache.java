package CollectionFramework.MapInterface;


//LRU Cache can be implemented in O(1) time using LinkedHashMap by enabling accessOrder and overriding removeEldestEntry()
import java.util.LinkedHashMap;
import java.util.Map;

/*
 * LRU Cache implementation
 * LRU = Least Recently Used
 */
public class LRUCache<K, V> extends LinkedHashMap<K, V> {

    private int capacity;

    /*
     * Constructor
     *
     * capacity → maximum number of entries allowed in cache
     *
     * true → accessOrder
     * means recently accessed entries move to the end
     */
    public LRUCache(int capacity) {
        super(capacity, 0.75f, true); // LinkedHashMap with access order
        this.capacity = capacity;
    }

    /*
     * This method is automatically called by LinkedHashMap
     * after every put() operation
     *
     * If it returns true → eldest entry is removed
     */
    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {

        // Remove least recently used entry
        return size() > capacity;
    }
}

 class LRUCacheDemo {
    public static void main(String[] args) {

        // Create LRU Cache with capacity = 3
        LRUCache<Integer, String> cache = new LRUCache<>(3);

        /*
         * Cache state:
         * 1=A
         */
        cache.put(1, "A");

        /*
         * Cache state:
         * 1=A, 2=B
         */
        cache.put(2, "B");

        /*
         * Cache state:
         * 1=A, 2=B, 3=C
         */
        cache.put(3, "C");

        /*
         * Access key 1
         * Order becomes:
         * 2=B, 3=C, 1=A
         */
        cache.get(1);

        /*
         * Adding new entry
         * Cache size exceeds capacity
         * Least recently used = key 2 → removed
         */
        cache.put(4, "D");

        /*
         * Final cache content:
         * 3=C, 1=A, 4=D
         */
        System.out.println(cache);
    }
}
