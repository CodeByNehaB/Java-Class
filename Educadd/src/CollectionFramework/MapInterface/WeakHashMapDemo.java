package CollectionFramework.MapInterface;

import java.util.WeakHashMap;
/*WeakHashMap is a Map where the keys are stored as weak references.
  *If a key is not strongly referenced anywhere else
  * JVM can garbage collect that key
  * The entry is automatically removed from the map
  * WeakHashMap is used when we want automatic removal of entries once keys are no longer in use, mainly to avoid memory leaks in caching scenarios.
 */
public class WeakHashMapDemo {

    public static void main(String[] args) {

        /*
         * WeakHashMap:
         * Keys are stored as WEAK references
         */
        WeakHashMap<String, Image> imageCache = new WeakHashMap<>();

        /*
         * Using new String() ensures keys are NOT stored in String Pool
         * so they can be garbage collected
         */
        String key1 = new String("img1");
        String key2 = new String("img2");

        imageCache.put(key1, new Image("Image 1"));
        imageCache.put(key2, new Image("Image 2"));

        System.out.println("Before GC: " + imageCache);

        /*
         * Removing strong references to keys
         * Now keys are eligible for Garbage Collection
         */
        key1 = null;
        key2 = null;

        // Requesting JVM to run GC
        System.gc();

        simulateApplicationRunning();

        /*
         * After GC:
         * Entries may be removed automatically
         */
        System.out.println("Cache after running: " + imageCache);
    }

    /*
     * Simulates application running
     * Gives GC enough time to execute
     */
    private static void simulateApplicationRunning() {
        try {
            System.out.println("Simulating application running...");
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

/*
 * Simple Image class used as value in WeakHashMap
 */
class Image {
    private String name;

    public Image(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}

