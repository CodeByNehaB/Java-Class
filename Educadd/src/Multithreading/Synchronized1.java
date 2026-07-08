package Multithreading;

public class Synchronized1 {

    public static void main(String[] args) throws InterruptedException {
        Counter counter = new Counter();

        MyThread2 t1 = new MyThread2(counter);
        MyThread2 t2 = new MyThread2(counter);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Final count: " + counter.getCount());
    }
}

class Counter {
    private int count = 0;

    // synchronized method
    public  synchronized  void  increment() {
        count++;
    }

    public int getCount() {
        return count;
    }
}

class MyThread2 extends Thread {
    private Counter counter;

    public MyThread2(Counter counter) {
        this.counter = counter;
    }

    public void run() {
        for (int i = 0; i < 1000; i++) {
            counter.increment();
        }
    }
}

