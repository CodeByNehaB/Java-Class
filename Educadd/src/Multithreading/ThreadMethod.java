package Multithreading;

public class ThreadMethod  extends Thread{
 /// start() method - start a new thread and internally calls run()
 // run() method - contains the code executed by the thread
    public void run(){
        System.out.println("Thread is started");
    }
    public static void main(String[] args) {
        ThreadMethod t1 =new ThreadMethod();
        t1.start();
    }
}
// pause the thread for  given millisecond

class sleepMethod extends Thread{
    public void run(){
        try {
            Thread.sleep(2000);
            System.out.println("After the 2 second");
        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }

    public static void main(String[] args) {
        sleepMethod t1 = new sleepMethod();
        t1.start();
    }
}

//join() - waits for another thread is finised

class joinMethod extends  Thread{

    @Override
    public void run() {
        try {
            Thread.sleep(1000);
            System.out.println("Child taken");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }

    public static void main(String[] args) throws InterruptedException {
      joinMethod t1 = new joinMethod();
      t1.start();  //that time this method will be run
      t1.join();

        System.out.println("Main Thread"); // wait for some time

    }
}

//yield() - pause current thread to allow other thread to be execute first

class yieldMethod extends  Thread{

    public void run(){
        for(int i =1; i<=3; i++){
            System.out.println(Thread.currentThread().getName());
            Thread.yield();
        }
    }

    public static void main(String[] args) {
        yieldMethod t1 = new yieldMethod();
        yieldMethod t2 = new yieldMethod();
        t1.start();
        t2.start();

    }


}


//interrupt() - interrupt a sleeping or waiting thread

class interruptMethod extends Thread{
    public void run(){
        try {
            Thread.sleep(2000);
            System.out.println("Thread is running smoothly");
        } catch (InterruptedException e) {
            throw new RuntimeException("Thread interrupted");
        }
    }

    public static void main(String[] args) {
        interruptMethod t1 = new interruptMethod();
        t1.start();
        t1.interrupt();
    }
}


//isAlive() -  check thread is alive or not means running or not

class isAliveMethod extends  Thread{
    public void run(){
        System.out.println("Running");
    }

    public static void main(String[] args) {
       isAliveMethod t1 = new isAliveMethod();
        System.out.println(t1.isAlive());
        t1.start();
        System.out.println(t1.isAlive());
    }
}

/* Getname and Setname() method - used for the get and set the thread name*/


class GetSetName extends  Thread{
    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName());
    }

    public static void main(String[] args) {
        GetSetName T1 = new GetSetName();
        T1.setName("My Thread");
        T1.start();
    }
}










