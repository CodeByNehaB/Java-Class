package CollectionFramework.listinterface;

import java.lang.reflect.Array;
import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class IteratorDemo {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(4);
        list.add(9);
        list.add(12);
        System.out.println(list);
        //iterating without iterator method
        for(int i: list){  // iterating the list element with for each loop
            System.out.println(i);
        }

         List<Integer> numbers= new CopyOnWriteArrayList<>();
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        numbers.add(4);
        numbers.add(5);
        System.out.println(numbers);

     for( Integer number: numbers) { //without ierator method
            if(number %2 ==0){
                numbers.remove(number);
            }
        }
        System.out.println(numbers);

     Iterator<Integer> itr = numbers.iterator();  //with iterator method
        while(itr.hasNext()){
            Integer number = itr.next();
            if(number %2 ==0){
                itr.remove();
            }
        }

        System.out.println(itr);



    }
}
