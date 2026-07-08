package com.Spring.Core;

public class Car {

  private   Engine  engine;
    //constructor injection
   /* public Car(Engine engine) {
        this.engine = engine;
    }*/

    //setter injection


    public void setEngine(Engine engine) {
        this.engine = engine;
    }

    public void drive(){
        engine.start();  // calling my engine method
        System.out.println("Car is started");
    }



}


/*

container started --->  bean instantiated ---> dependency injected --->
custom init() method --> custom utility method ---> custom destroy method().
 */