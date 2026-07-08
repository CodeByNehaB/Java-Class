package Multithreading;
/*
A lambda expression is a shorter way to write an implementation of a functional interface (an interface with only one abstract method).
 */
public class LambaExperssion {
    public static void main(String[] args) {
        Thread t = new Thread(() -> {
            System.out.println("Hello");
        });

        t.start();
    }



















/*
    public static void main(String[] args) {
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                System.out.println("Hello");
            }
        };
        Thread t1=  new Thread(runnable);
        t1.start();
    }*/
}
