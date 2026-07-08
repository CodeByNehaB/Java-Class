package Multithreading;


class SharedResource{  //this is task for communicate
    private int data;   // store the produced data

    private boolean hasData; // if true -data is ready to consume or if false -buffer is empty
 // with synchronized only one thread enter at a time
    public synchronized void produce(int value){
     while(hasData) {
         try {
             wait();
         } catch (InterruptedException e) {
             throw new RuntimeException(e);
         }

       }
        data = value;
        hasData = true;  // means consumer has not taken previous  value or Producer  wait
        notify();   // wake for waiting consume when buffer is empty

    }

    public synchronized int consume(){
          while(!hasData){
              try {
                  wait();
              } catch (InterruptedException e) {
                  throw new RuntimeException(e);
              }
          }
           hasData = false;  // no data available consumer waits
          notify();   // producer to produce next value
          return data;
    }

}

class Producer implements Runnable{
     private SharedResource resource;

     public Producer(SharedResource resource){
         this.resource = resource;
     }

     public void run(){
         // produce number 0 to 9
         for(int i =0; i<10; i++){
             resource.produce(i);
             System.out.println("Produced "+ i);
         }
     }

}

class Consumer implements Runnable{
    private SharedResource resource;

    public Consumer(SharedResource resource){
        this.resource = resource;
    }

    public  void run(){
        //consume the same value
        for(int i =0; i<10; i++){
            int value = resource.consume();
            System.out.println("Consumed " + value);
        }
    }
}

public class ThreadCommunicationDemo {
    public static void main(String[] args) {


        SharedResource resource = new SharedResource();
        Thread producerThread = new Thread(new Producer(resource));
        Thread consumerThread = new Thread(new Consumer(resource));

        producerThread.start();
        consumerThread.start();
    }

}


n














/*
* In a multithreading environment thread often need to communicate and coordinate with each other to accomplish a task.
* without proper communication mechanism, thread might end up in inefficient busy-waiting states, leading to wastage of cpu resource and potential deadlock
* with this three method thread is communicate -
*  1. Wait
*  2.notify
*  3. notifyAll
*
*
* */