package CollectionFramework.MapInterface;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;


// HashMap first checks hashCode(), then confirms equality using equals()
public class HashCodeAndEqualsMethod {

    public static void main(String[] args) {

        // HashMap with Person as KEY and String as VALUE
        HashMap<Person, String> map = new HashMap<>();

        // Creating Person objects
        Person p1 = new Person("Alice", 1);
        Person p2 = new Person("Bob", 2);
        Person p3 = new Person("Alice", 1); // same data as p1

        /*
         * Step 1:
         * p1.hashCode() is calculated
         * Bucket is selected
         * Entry is stored
         */
        map.put(p1, "Engineer");
        System.out.println(map);
        /*
         * Step 2:
         * p2.hashCode() is different
         * Stored in a different bucket
         */
        map.put(p2, "Designer");

        /*
         * Step 3:
         * p3.hashCode() == p1.hashCode()
         * Same bucket is found  -- storing in different diff address
         * equals(p1, p3) → true
         * Value of p1 is REPLACED
         */
        map.put(p3, "Manager");

        System.out.println(map);

        // String already has proper equals() and hashCode()
        Map<String, Integer> map1 = new HashMap<>();  // second ex
        map1.put("Shubham", 90);
        map1.put("Rani", 92);

        // Same key "Shubham" → value replaced
        map1.put("Shubham", 99);

        // Final output
        System.out.println("Hashmap size: " + map.size());   // 2
        System.out.println("value of p1 : " + map.get(p1)); // Manager
        System.out.println("value of p3 : " + map.get(p3)); // Manager


        System.out.println(map1);
    }
}

// Custom class used as KEY in HashMap
class Person {

    private String name;
    private int id;

    // Constructor to initialize object
    public Person(String name, int id) {
        this.name = name;
        this.id = id;
    }

    // Getter methods
    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    /*
     * hashCode():
     * Used by HashMap to find the bucket
     * Same data → same hashCode
     */
    @Override
    public int hashCode() {
        return Objects.hash(name, id);
    }

    /*
     * equals():
     * Used by HashMap to check if key already exists
     * If true → value is replaced
     */
    @Override
    public boolean equals(Object obj) {

        // Same reference
        if (this == obj)
            return true;

        // Null check
        if (obj == null)
            return false;

        // Class check
        if (getClass() != obj.getClass())
            return false;

        // Type casting
        Person other = (Person) obj;

        // Comparing actual data
        return id == other.id &&
                Objects.equals(name, other.name);
    }

    // Helpful for debugging
    @Override
    public String toString() {
        return "id: " + id + ", name: " + name;
    }
}
