package Multithreading;

public class LockDemo {

    public static void main(String[] args) {
        BankAcount bankAcount = new BankAcount(); /// create object of the backAcccount class
        Runnable task = new Runnable() { // using runnable  with lambda method
            @Override
            public void run() {
                bankAcount.withdraw(50);
            } // in this run method from bankAccount money is withdraw
        };
        // two thread withdraw money from same bank account at same time

        Thread t1 = new Thread(task, "Thread 1"); // FIRST PERSON
        Thread t2 = new Thread(task, "Thread 2"); // second person

        t1.start();
        try {
            t1.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        t2.start();
    }
}


class BankAcount{
    private int balance = 100;  //private variable is create

  // because of synchronized keyword first thread will completed entire execution after that second thread will work.
    public synchronized void withdraw(int amount){
        System.out.println(Thread.currentThread().getName() + " Attempting to withdraw " + amount);
        if(balance >= amount){   //if balance is greater than amount thread will be sleep for 3 sec at that time any exception will come try and catch block will handle this exception
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            balance = balance - amount;  // after withdraw i want to check remaining balance
            System.out.println(Thread.currentThread().getName() + " Completed withdrawal, Remaining balance " + amount);

        }else{
            System.out.println(Thread.currentThread().getName() + " insufficient balance");  //if balance is less than amount the print this message
        }
    }
}
































/*
Locks - it is  an interface we will create object of a lock
Type of lock -
 1. Intrinsic - there are built into every object in java. when you are using synchronized keyword, you are using these automatic locks. // this lock using with synchronization
 2. Explicit - These are more advanced locks you can control yourself using the lock class from concurrent locks. // without synchronized keyword


 */