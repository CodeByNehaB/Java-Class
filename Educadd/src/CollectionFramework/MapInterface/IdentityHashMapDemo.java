package CollectionFramework.MapInterface;
/*
HashMap
     key1.equals(key2) → true
   * Same key → value replaced
   * Size = 1

IdentityHashMap
    key1 == key2 → false
    Different memory locations
    Both keys stored
    Size = 2
 IdentityHashMap compares keys using == instead of equals() and is used when object identity matters more than logical equality.
*/
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;

public class IdentityHashMapDemo {
    public static void main(String[] args) {

        // Two DIFFERENT objects with SAME content
        String key1 = new String("key");
        String key2 = new String("key");  // value is same but object is different

        // HashMap uses equals() and hashCode()
        Map<String, Integer> hashMap = new HashMap<>();

        // IdentityHashMap uses == (reference comparison)
        Map<String, Integer> identityMap = new IdentityHashMap<>();

        // HashMap behavior
        hashMap.put(key1, 1);
        hashMap.put(key2, 2); // replaces value because keys are equal

        // IdentityHashMap behavior
        identityMap.put(key1, 1);
        identityMap.put(key2, 2); // treated as different keys

        System.out.println("HashMap: " + hashMap);
        System.out.println("IdentityHashMap: " + identityMap);

        System.out.println("key1.equals(key2): " + key1.equals(key2));
        System.out.println("key1 == key2: " + (key1 == key2));
    }
}

