package Multithreading;

public class MyThread1 extends Thread{
 // contructor of the run method
    public MyThread1(String name){
        super(name);
    } // set the thread name
     public void run(){
         for(int i =0 ; i<5; i++){
             String a = " ";
             for(int j =0; j<1000; j++){
                 a += "a";
             }
             System.out.println(Thread.currentThread().getName()+ " priority " + Thread.currentThread().getPriority()+ " -count: "+ i);

             try{
                 Thread.sleep(2000);
             }catch (InterruptedException e){
                 System.out.println(e);
             }
         }
     }

    public static void main(String[] args) throws InterruptedException {
        MyThread1 t1 = new MyThread1("Low priority thread");
      MyThread1 t2 = new MyThread1("Medium priority Thread");
       MyThread1 t3 = new MyThread1("High priority Thread");

     t1.setPriority(Thread.MIN_PRIORITY);
     t2.setPriority(Thread.NORM_PRIORITY);
     t3.setPriority(Thread.MAX_PRIORITY);

     t1.start();
     t1.join();
     t2.start();
     t2.join();
     t3.start();




    }


}
