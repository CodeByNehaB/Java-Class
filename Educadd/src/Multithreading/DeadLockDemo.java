package Multithreading;

public class DeadLockDemo {

    public static void main(String[] args) {
        // object of a class pen and paper
        Pen pen = new Pen();
        Paper paper = new Paper();
    // here you are using runnable
        Thread t1 = new Thread(new Task1(pen, paper), "Thread-1 ");
        Thread t2 = new Thread(new Task2(pen, paper), "Thread-2 ");

        t1.start();
        t2.start();
    }
}


class Pen{
    //method for pen
    public synchronized   void writeWithPenAndPaper(Paper paper){
        System.out.println(Thread.currentThread().getName() + " is using pen " + this + " and trying for Paper");
        paper.finishWriting();
    }

    public  synchronized void finishWriting(){
        System.out.println(Thread.currentThread().getName() + "Finished using pen " +this);
    }
}


class Paper{
    public   synchronized  void writeWithPaperAndPen(Pen pen){
        System.out.println(Thread.currentThread().getName() + "is using paper " + this + " and trying to Pen ");
        pen.finishWriting();


    }

    public synchronized   void finishWriting(){
        System.out.println(Thread.currentThread().getName() + "finished using paper "+ this);
    }
}


class Task1 implements  Runnable{  // using for two thread
    private Pen pen;
    private Paper paper;
   //getter and setter of the variable
    public Task1(Pen pen, Paper paper){
        this.pen = pen;
        this.paper= paper;
    }
// constructor method or running method for thread
    public void run(){
        pen.writeWithPenAndPaper(paper);
    }
}



class Task2 implements Runnable{
    private Pen pen;
    private Paper paper;


    public Task2(Pen pen, Paper paper){
        this.pen = pen;
        this.paper= paper;
    }

    public void run(){
  // pen is locked
        synchronized (pen){
            paper.writeWithPaperAndPen(pen);
        }
    }


}


