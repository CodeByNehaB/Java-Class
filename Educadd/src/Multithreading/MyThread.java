package Multithreading;


/* Thread lifecycle - A lifecycle of thread in java consist state which a thread can move through during execution
   new --- runnable --- running ----blocking/waiting ---- terminated.

   new  - when a thread is create but ready to start  that is called new state
   runnable - when thread is start but ready to run that is called runnable state
   running - when thread is executing the program or run the program called running state
   blocking - Thread blocked or waiting for the another thread of lock .
   Terminated - When some error or thread execution is completed that is in terminated state
 */
public class MyThread extends  Thread{
     public void run() { // run method used to running state
            System.out.println("Running");

         try {
                Thread.sleep(2000); // stop for a two second

            } catch (InterruptedException e) {
                System.out.println(e);

            }
        }
    public static void main(String[] args) throws InterruptedException {
        MyThread t1 = new MyThread(); // thread is created
        System.out.println(t1.getState()); // check the name of the state
        t1.start();
        System.out.println(t1.getState());
    Thread.sleep(100);
        System.out.println(t1.getState());
      t1.join(); // complted the first thread
        System.out.println(t1.getState());


    }
}
