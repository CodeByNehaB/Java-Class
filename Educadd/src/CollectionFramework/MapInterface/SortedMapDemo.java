package CollectionFramework.MapInterface;

import java.util.SortedMap;
import java.util.TreeMap;

/*
sorted map is an interface that extends map and guarantees that the entries are sorted based on the keys, either in their natural ordering or by a specified comparator.
*/
public class SortedMapDemo {
    public static void main(String[] args) {
        SortedMap<Integer ,String> map = new TreeMap<>((a, b) ->b -a);// lambda function
        map.put(91, "Vivek");
        map.put(78, "Shubham");
        map.put(99  , "Mohit" );
   //    map.put(null, "Vipul");
        System.out.println(map);


        System.out.println(map.firstKey());
        System.out.println(map.lastKey());
        System.out.println(map.headMap(91));
        System.out.println(map.tailMap(91));


    }
}
