package CollectionFramework.MapInterface;


import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class HashMapDemo {
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();
        //add element in map
        map.put(1, "Akshit");
        map.put(2, "SHUBHAM");
        map.put(34, "Tushar");
        map.put(null, "vipul");
        System.out.println(map);

        //access element in map
        String student = map.get(34);
        System.out.println(student);
        String s  = map.get(23);
        System.out.println(s);

        //check element is available
        System.out.println(map.containsKey(2));
        System.out.println(map.containsValue("SHUBHAM"));

        //iterate keys
 /*       for(int i : map.keySet()){
            System.out.println(map.get(i));
        }
*/

        //map entry set  iterate with
        Set<Map.Entry<Integer, String>> entries = map.entrySet();

        for(Map.Entry<Integer, String> entry :entries){
            entry.setValue(entry.getValue().toUpperCase());
        }
        System.out.println(map);

        map.remove(2);
        System.out.println(map);



    }
}
