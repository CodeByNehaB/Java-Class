package CollectionFramework.setInterface;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class SetInterfaceDemo {

    public static void main(String[] args) {

        /*
         * Creating a HashSet
         * Set does NOT allow duplicate elements
         */
        Set<String> set = new HashSet<>();

        // ---------------- BASIC METHODS ----------------

        // add() → adds element to set
        set.add("Apple");
        set.add("Banana");
        set.add("Orange");
        set.add("Apple"); // duplicate → ignored

        System.out.println("Set after add(): " + set);

        // size() → number of elements
        System.out.println("Size: " + set.size());

        // contains() → checks element presence
        System.out.println("Contains Apple? " + set.contains("Apple"));

        // isEmpty() → checks if set is empty
        System.out.println("Is empty? " + set.isEmpty());

        // remove() → removes element
        set.remove("Banana");
        System.out.println("After remove(): " + set);

        // ---------------- ITERATION METHODS ----------------

        // iterator() → iterate using Iterator
        System.out.println("Using Iterator:");
        Iterator<String> itr = set.iterator();
        while (itr.hasNext()) {
            System.out.println(itr.next());
        }

        // ---------------- BULK OPERATIONS ----------------

        Set<String> set2 = new HashSet<>();
        set2.add("Orange");
        set2.add("Grapes");
        set2.add("Mango");

        /*
         * addAll() → union of two sets
         */
        set.addAll(set2);
        System.out.println("After addAll(): " + set);

        /*
         * removeAll() → removes common elements
         */
        set.removeAll(set2);
        System.out.println("After removeAll(): " + set);

        /*
         * retainAll() → keeps only common elements
         */
        set.add("Orange");
        set.add("Mango");
        set.retainAll(set2);
        System.out.println("After retainAll(): " + set);

        // ---------------- ARRAY CONVERSION ----------------

        /*
         * toArray() → converts set to array
         */
        Object[] arr = set.toArray();
        System.out.println("Array elements:");
        for (Object o : arr) {
            System.out.println(o);
        }

        // ---------------- CLEAR ----------------

        // clear() → removes all elements
        set.clear();
        System.out.println("After clear(): " + set);

        // isEmpty() after clear
        System.out.println("Is empty now? " + set.isEmpty());
    }
}

