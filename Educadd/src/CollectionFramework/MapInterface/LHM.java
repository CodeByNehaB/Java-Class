package CollectionFramework.MapInterface;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class LHM {
    public static void main(String[] args) {

        /*
         * LinkedHashMap constructor:
         * 11   → initial capacity
         * 0.3f → load factor
         * true → accessOrder
         *
         * accessOrder = true
         * means elements are ordered based on ACCESS (get/put),
         * not insertion order.
         *
         * Internally uses:
         * HashMap + Doubly Linked List
         */
        LinkedHashMap<String, Integer> linkedHashMap =
                new LinkedHashMap<>(11, 0.3f, true);

        // Insertion order
        linkedHashMap.put("Orange", 10);
        linkedHashMap.put("Apple", 20);
        linkedHashMap.put("Guava", 13);
        System.out.println(linkedHashMap);
        /*
         * Accessing elements:
         * These keys will move to the END
         * because accessOrder = true
         */
        linkedHashMap.get("Apple");
        linkedHashMap.get("Orange");
        System.out.println(linkedHashMap);
        /*
         * Iteration order will be:
         * Guava → Apple → Orange
         */
        for (Map.Entry<String, Integer> entry : linkedHashMap.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        System.out.println("---------------");

        /*
         * Normal HashMap:
         * - No order guaranteed
         */
        HashMap<String, Integer> hashMap = new HashMap<>();

        hashMap.put("Shubham", 91);
        hashMap.put("Bob", 80);
        hashMap.put("Akshit", 78);
        System.out.println(hashMap);
        /*
         * Creating LinkedHashMap from HashMap
         * Order depends on HashMap iteration order (NOT guaranteed)
         */
        LinkedHashMap<String, Integer> linkedHashMap1 =
                new LinkedHashMap<>(hashMap);

        /*
         * getOrDefault():
         * If key not found → returns default value
         * No insertion happens
         */
        Integer res = hashMap.getOrDefault("Vipul", 0);
        System.out.println("Vipul marks: " + res);

        /*
         * putIfAbsent():
         * Inserts ONLY if key is NOT present
         * "Shubham" already exists → value NOT replaced
         */
        hashMap.putIfAbsent("Shubham", 92);

        // Final HashMap output
        System.out.println(hashMap);
    }
}

