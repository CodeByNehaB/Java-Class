package CollectionFramework.MapInterface;

import java.util.HashMap;
import java.util.Hashtable;

public class HashtableDemo {
    public static void main(String[] args) {
        Hashtable<Integer, String> hashtable = new Hashtable<>();
        /* Hashtable is sunchronized
        no null key or value
        legacy class, concurrentHashmap
        slower then hashmap

         */
        hashtable.put(1, "Apple");
        hashtable.put(2, "Banana");
        hashtable.put(3, "Cherry");
        System.out.println(hashtable);
        System.out.println("Value for key 2: "+ hashtable.get(2));
        System.out.println("Does key 3 exits  " + hashtable.containsKey(3));
        hashtable.remove(1);


        HashMap<Integer, String> map = new HashMap<>();
        Thread t1 = new Thread(() ->{
            for(int i =0; i<1000; i++){
                map.put(i, "Thread1");
            }
        });
        Thread t2 = new Thread(() ->{
            for(int i =1000; i<2000; i++){
                map.put(i, "Thread2");
            }
        });
        t1.start();
        t2.start();
        try{
            t1.join();
            t2.join();
        }catch(InterruptedException e){
            e.printStackTrace();
        }
        System.out.println("Final size of hashmap: " + map.size());

    }
}
