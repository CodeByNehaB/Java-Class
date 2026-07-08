package CollectionFramework.MapInterface;

import java.util.Map;
import java.util.TreeMap;

public class TMs {
    public static void main(String[] args) {
        /* Tree map - this is unsynchronized collection  class it means it is using in thread- safe
        in this can not have null key but can have null values.
        * */

        /* diff between hashmap  and treemap
        hashmap maintain no order but tree maintains order
        hashmap only one null key  but in treemap no null key only null value
        it is no duplicate data only used for key value pair but treemap used in thread- safe.
         */

        Map<Integer, String> map = new TreeMap<>();

        map.put(101, "A");
        map.put(102, "B");
        map.put(103, "C");
        map.put(104, "D");
        System.out.println(map);


        System.out.println(map.containsKey(101));
        System.out.println(map.containsValue("A"));
        System.out.println(map.get(102));
        System.out.println(map.remove(103));
        System.out.println(map);



    }
}
