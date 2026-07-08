package CollectionFramework.MapInterface;

/*
Map - a map is object that maps key to value. it cannot contain duplicate keys and each key can map to at most one value.
map does not extend collection interface

key characteristic -
 1. key-value pair - each entry in a map consist of a key and a value.
 2. unique keys - No two entries can have the same key.
 3. one value per key - Each key maps toa single value.
 4. order - some implementation maintain insertion order.
 5.unordered - does not maintain may order of its element
 6. allow null key and values - can have one null key and multiple null value.
7. synchronized - Not thread-safe require external synchronization if used in a multi-threaded context.


/Internal Structure of HashMap
basic component -
  1. Key - The identifier used to retreive the value
  2. value - data associated with the key
  3. bucket - A place where key-value pair are sorted think of bucket as cell in a list(array).
  4. Hash function - convert a key into an index (bucket location) for storage.

  what is hash function - A hash function is an algorithm that takes an input(or keys) and return a fixed-size string of bytes, typically a numeric value. The output is known as a hash code, hash value or simply hash.

How to store data in hashmap
 1 - Hashing the key
 2- calculating the index  - int index = hashcode % arraysize;
 3. storing in the bucket



Handling collision  - since different key can generate the same index(called collision),
hashmap uses a technique to handle this situation.java hashmap uses linkedlist for this.




 */






public class Hash {
    public static void main(String[] args) {
        System.out.println(simpleHash("okk"));

    }

    public static int simpleHash(String key){  // method

        int sum =0;
        for(char c: key.toCharArray()){
            sum += (int) c;
        }
        return sum% 10;
    }
}











