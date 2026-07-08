package com.Spring.Core.lifecycle;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
    public static void main(String[] args) {

        ApplicationContext context = new ClassPathXmlApplicationContext("lifecycleConfig.xml");
        HelloWorld helloWorld = (HelloWorld) context.getBean("hello");
        System.out.println(helloWorld);

        FirstProgram firstProgram = (FirstProgram) context.getBean("hello2");
        System.out.println(firstProgram);
    }
}
