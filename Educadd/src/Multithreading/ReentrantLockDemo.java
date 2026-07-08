package Multithreading;

import java.util.concurrent.locks.ReentrantLock;
/*
A ReentrantLock is a lock from java.util.concurrent.locks that allows the same thread to acquire the same lock multiple times without causing a deadlock.

“Reentrant” = the thread can re-enter the locked section.

If a thread locks it N times, it must unlock it N times.
 */
public class ReentrantLockDemo {

     private final ReentrantLock lock = new ReentrantLock();    /// object of the lock but in reentrant lock is should be in final

     public void outerMethod(){
         lock.lock();
         try{
             System.out.println("Outer method locked by " + Thread.currentThread().getName());
             innerMethod() ; // same thread acquire lock again
         }finally { // whenever you want to unlock the lock always it should be finally block   if we are not using finalyy block deadlock problem will be occur
             lock.unlock();
             System.out.println("Outer method is unlock by " + Thread.currentThread().getName());
         }
     }

     public void innerMethod(){
         lock.lock();
         try{
             System.out.println( "Inner method is locked by" + Thread.currentThread().getName());






         }finally {
             lock.unlock();
             System.out.println("Inner method is unlock by" + Thread.currentThread().getName());
         }
     }
/*one lock is depend upon another lock*/
    public static void main(String[] args) {
         ReentrantLockDemo obj = new ReentrantLockDemo();

         Thread t = new Thread(obj::outerMethod);
         t.start();
    }

}




