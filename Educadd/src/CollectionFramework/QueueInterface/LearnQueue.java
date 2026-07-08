package CollectionFramework.QueueInterface;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;
/*
 * A data Structure that works on the FIFO(First In First Order) principle
 * element are added at the end and removed from the front
 */

public class LearnQueue {
    public static void main(String[] args) {
    Queue<Integer> queue = new LinkedList<>();
        queue.add(1); /// add element in the queue\
        queue.add(2);
        queue.add(9);
        System.out.println(queue);
        System.out.println("size of the queue:" + queue.size());   // check the size of the queue
//if queue is empty its throw exception(error)
        System.out.println(queue.remove()); // throws exception if empty
        System.out.println("After remove the queue element: "+ queue);
        System.out.println(queue.poll());



       // System.out.println(queue.element()); // throws the exception if empty
        System.out.println(queue.peek());

        Queue<Integer> queue1 = new ArrayBlockingQueue<>(2);
        System.out.println(queue1.add(1));
        System.out.println(queue.offer(2));



    }
}
