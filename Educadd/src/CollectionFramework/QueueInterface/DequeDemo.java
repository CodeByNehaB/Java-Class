package CollectionFramework.QueueInterface;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;

public class DequeDemo {
    public static void main(String[] args) {
        //double ended queue
        //allow insertion and removal from both ends
        // versatile than regular queue and stacks because they support all the operations of both



        /*
        INSERTION METHOD

        addFirst(E e): Inserts the specified element at the front.
        addLast(E e): Inserts the specified element at the end.
        offerFirst(E e): Inserts the specified element at the front if possible
        offerLast(E e): Inserts the specified elements at the end if possible.


         */


        /*
        REMOVAL METHOD

        removeFirst() - Retrieves and remove the first elements.
        removeLast() - Retrieves and remove the last elements.
        pollFirst() - Retrieves and removes the last element or returns null if empty.
        pollLast() - Retrieves and removes the last element or return null if empty.


         */

        /*
        EXAMINATION METHODS

        getFirst() - Retrieves but does not remove, the first element.
        getLast() - Retrieves , but does not remove, the last elements.
        peeekFirst() - Retrieves, but does not remove, the first elements, or returns null if empty.
        peekLast() - Retrieves , but does not remove the last element or return null if empty.


         */

        /*STACK METHOD
          push(E e): Adds an element at the front
          pop(E e): Removes and return the first element
         */


        Deque<Integer> queue =  new ArrayDeque<>();  // faster iteration, low memory, nol null allowed
        //circular, head and tail
        //no need to shift element just shift head and tail
        queue.addFirst(10);
        queue.addLast(20);
        queue.offerFirst(5);
        queue.offerLast(25);
        System.out.println(queue);

        System.out.println(queue.getLast());

        queue.removeFirst();
        System.out.println("After removing first element:" + queue);
        queue.removeLast();
        System.out.println("After removing last element:" + queue);
        queue.pollLast();

        System.out.println(queue);

        for(int num: queue){
            System.out.println(num);
        }
        Deque<Integer> queue2 = new LinkedList<>();












    }
}
