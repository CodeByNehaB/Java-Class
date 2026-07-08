package com.springcore.sterotype;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("sterotypeconfig.xml");
        Student student = context.getBean("ob",Student.class);
        System.out.println(student);
        System.out.println(student.getAddress());

        //hash value
        System.out.println(student.hashCode());
        Student student2 = context.getBean("ob",Student.class);
        System.out.println(student2);
        System.out.println(student2.hashCode());

        //same class different onbject so value will come same or diff

         SpeLDemo speLDemo = context.getBean(SpeLDemo.class);
         speLDemo.show();

    }
}
                                                                                                                            