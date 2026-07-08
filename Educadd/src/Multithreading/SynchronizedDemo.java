package Multithreading;

/*
what?
     synchronized is a keyword in Java used to control multiple threads’ access to shared resources.
     Its main purpose is to:

        Prevent race conditions
        Ensure thread safety
        Allow only one thread at a time to execute a critical section of code
  why?
    When multiple threads access the same variable/object at the same time, problems can occur.
what he do-
        When a method/block is marked synchronized:
                   A lock (monitor) is acquired on the object
                   Only one thread can hold that lock at a time
                   Other threads must wait until the lock is released
 */

/* Synchronized instance method
Lock is applied on the current object (this).
Only one thread per object can execute the method at a time.*/


class Printer {
    // using shychronized keyword in the instance method
    public   synchronized void printDocument(String name) {
        System.out.println("Printing started: " + name);
        try { Thread.sleep(1000); } catch (Exception e) {}
        System.out.println("Printing finished: " + name);
    }
}

class Employee extends Thread {
    Printer printer;
    String doc;
  // for this create getter and setter
    Employee(Printer printer, String doc) {
        this.printer = printer;
        this.doc = doc;
    }
    // constructor call
    public void run() {
        printer.printDocument(doc);
    }
}
/*
public class SynchronizedDemo {
    public static void main(String[] args) {
        //object of printer class
        Printer p = new Printer();
    // created two thread for this document access
        Employee e1 = new Employee(p, "Report");
        Employee e2 = new Employee(p, "Invoice");

        e1.start();
        e2.start();
    }
}*/

/*
Synchronized block
Lock only a critical part of code*/
class TicketSystem {
    int seats = 5;

    /// create a lock for this obeject
    Object lock = new Object();

    public void bookSeat(String name) {
        System.out.println(name + " is trying to book");


        synchronized (lock) {
            if (seats > 0) {
                System.out.println(name + " booked a seat");
                seats--;
            } else {
                System.out.println("No seats for " + name);
            }
        }

        System.out.println(name + " process completed");
    }
}

class User extends Thread {
    TicketSystem system;
    String name;
   // creating constructor method for the user variable
    User(TicketSystem system, String name) {
        this.system = system;
        this.name = name;
    }

    public void run() {
        system.bookSeat(name);
    }
}


/* Synchronised static
*Lock on class, not object.
Even if multiple objects exist → only one thread across all objects.
*/
class CompanyDB {

    //static variable of the totalEmployees of the company
    static int totalEmployees = 0;
  // before the keyword using static
    public static synchronized void hireEmployee(String branch) {
        totalEmployees++;
        System.out.println(branch + " hired. Total: " + totalEmployees);
        try { Thread.sleep(500); } catch (Exception e) {}
    }
}

class Branch extends Thread {
    String name;
    // getter of the object
    Branch(String name) {
        this.name = name;
    }

    public void run() {
        for (int i = 0; i < 3; i++) {
            CompanyDB.hireEmployee(name);
        }
    }
}

class Test2 {
    public static void main(String[] args) {
        Branch b1 = new Branch("Bangalore");
        Branch b2 = new Branch("Delhi");

        b1.start();
        b2.start();
    }
}