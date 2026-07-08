package com.Spring.Core;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args ){
         ApplicationContext context = new ClassPathXmlApplicationContext("Config.xml");
        Car car = (Car) context.getBean("car");
        car.drive();


        //Annotation
    }
}
