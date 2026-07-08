package com.springcore.ref;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("refconfig.xml");
         A  temp = (A) context.getBean("aref");
        System.out.println(temp);

        System.out.println(temp.getOb().getY()); // WE GET Y  property of B object
        System.out.println(temp.getX()); // we get x property of A object
        System.out.println(temp.getOb());


    }
}
