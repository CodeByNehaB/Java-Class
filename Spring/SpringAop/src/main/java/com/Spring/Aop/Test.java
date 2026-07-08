package com.Spring.Aop;

import com.Spring.Aop.services.PaymentService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("config.xml");
         PaymentService paymentService = context.getBean("payment", PaymentService.class);

         paymentService.makePayment();


    }
}
