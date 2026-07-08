package com.springcore.lifecycle;

import com.springcore.ref.B;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
    public static void main(String[] args) {
      /*  ApplicationContext context = new ClassPathXmlApplicationContext("lifeCycleconfig.xml");
        Bike b = (Bike)  context.getBean("bike");
        System.out.println(b);

*/
       AbstractApplicationContext context = new ClassPathXmlApplicationContext("lifeCycleconfig.xml");
        Bike b = (Bike)  context.getBean("bike");
        System.out.println(b);
        context.registerShutdownHook(); // destroy the code

        System.out.println("------------------*********----------");
        Car c = (Car) context.getBean("car");
        System.out.println(c);


        System.out.println("/*/*//*----------**********---------");

        Plane p = (Plane) context.getBean("example");
        System.out.println(p);
    }
}
