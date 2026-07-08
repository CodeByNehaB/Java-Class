package CollectionFramework.QueueInterface;

import java.util.Deque;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;

public class PrioritysQueue {
    public static void main(String[] args) {

        //part of the queue interface
        //orders elements based on their natural ordering(for primitives lowest first)
        // custom comparator for customised ordering
        //does not allow null elements

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.add(15);
        pq.add(10);
        pq.add(30);
        pq.add(5);
        System.out.println(pq); // not sorted
        System.out.println(pq.peek());


        while(!pq.isEmpty()){
            System.out.println(pq.poll());
        }

        //internal working
        //PriorityQueue is implemented as a min-heap by default(for natural ordering)








    }
}
