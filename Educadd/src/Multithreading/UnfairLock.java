package Multithreading;

import java.util.concurrent.locks.ReentrantLock;

/*
When multiple threads are waiting:

The lock does NOT guarantee FIFO order Any thread can grab the lock when it becomes free even a newly arrived thread can “jump ahead” This is also called barging.
 */
public class UnfairLock {
         private final ReentrantLock lock = new ReentrantLock(); // non-fair

        public void process(){
            System.out.println(Thread.currentThread().getName() + "trying to acquire lock");

            lock.lock();
            try{
                System.out.println(Thread.currentThread().getName() + " Acquired lock");
                try{
                    Thread.sleep(2000);
                }catch (InterruptedException e){
                    e.printStackTrace();
                }
            }finally {
                System.out.println(Thread.currentThread().getName() + "releasing lock");
                lock.unlock();
            }
        }
}

class Testserver{
    public static void main(String[] args) {
         UnfairLock server = new UnfairLock();

         Runnable task = server::process;

         for(int i =1; i<= 5; i++){
             new Thread(task, "customer- " +i).start();
         }
    }
}


