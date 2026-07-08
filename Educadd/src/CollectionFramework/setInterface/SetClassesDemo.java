package CollectionFramework.setInterface;

import java.util.LinkedHashSet;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class SetClassesDemo {

    public static void main(String[] args) {

        /*
         * ---------------- HashSet ----------------
         * - No order maintained
         * - Fastest performance
         * - Allows one null
         */
        Set<String> hashSet = new HashSet<>();
        hashSet.add("Banana");
        hashSet.add("Apple");
        hashSet.add("Orange");
        hashSet.add("Apple"); // duplicate ignored
        hashSet.add(null);

        System.out.println("HashSet: " + hashSet);

        /*
         * ---------------- LinkedHashSet ----------------
         * - Maintains insertion order
         * - Slightly slower than HashSet
         * - Allows one null
         */
        Set<String> linkedHashSet = new LinkedHashSet<>();
        linkedHashSet.add("Banana");
        linkedHashSet.add("Apple");
        linkedHashSet.add("Orange");
        linkedHashSet.add("Apple"); // duplicate ignored
        linkedHashSet.add(null);

        System.out.println("LinkedHashSet: " + linkedHashSet);

        /*
         * ---------------- TreeSet ----------------
         * - Sorted order (natural ordering)
         * - Does NOT allow null
         * - Slower (uses Red-Black Tree)
         */
        Set<String> treeSet = new TreeSet<>();
        treeSet.add("Banana");
        treeSet.add("Apple");
        treeSet.add("Orange");
        treeSet.add("Apple"); // duplicate ignored

        System.out.println("TreeSet: " + treeSet);
    }
}

