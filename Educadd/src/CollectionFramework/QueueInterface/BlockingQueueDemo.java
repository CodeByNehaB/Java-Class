package CollectionFramework.QueueInterface;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.LinkedBlockingQueue;


//thread safe queue
//wait for queue to become non-empty / wait for space
//simplify concurrency problems like producer-consumer
//standard queue --> immediately
//blocking queue
        /*
        put --> blocks if the queue is full until space becomes available
        take ---> blocks if the queue is empty until an element becomes available
        offer --> waits for space to become available up to the specified timeout

         */

public class BlockingQueueDemo {
    public static void main(String[] args) {


        BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(5);

        //Abound blocking queue backed by an array
        Thread producer = new Thread(new Producer(queue));
        Thread consumer = new Thread(new Consumer(queue));

        producer.start();
        consumer.start();


        




    }
}


class Producer implements  Runnable{
    private  BlockingQueue<Integer> queue;
    private int value =0;

    public Producer(BlockingQueue<Integer> queue){
        this.queue = queue;
    }

    public void run(){
        while(true){
            try{
                System.out.println("Producer produced: " + value);
                queue.put(value++);
                Thread.sleep(500);

            } catch(Exception e){
                Thread.currentThread().interrupt();
                System.out.println("Producer interrupted");
            }
        }
    }
}

//multithreading topic
class Consumer implements  Runnable{
    private  BlockingQueue<Integer> queue;


    public Consumer(BlockingQueue<Integer> queue){
        this.queue = queue;
    }

    public void run(){
        while(true){
            try{
                Integer value = queue.take();
                System.out.println("Consumer consumed: " + value);
                queue.put(value);
                Thread.sleep(500);

            } catch(Exception e){
                Thread.currentThread().interrupt();
                System.out.println("Consumer interrupted");
            }
        }
    }
}