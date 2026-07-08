package com.springcore.standalone;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;



public class Test {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("standaloneconfig.xml");
        Person p1 = context.getBean("Person1", Person.class);
        System.out.println(p1);

      System.out.println(p1.getFriends().getClass().getName());
        Person p2 = context.getBean("Person2", Person.class);
        System.out.println(p2);
/*
        Person p3 = context.getBean("Person3", Person.class);
        System.out.println(p3);
*/


    }
}
