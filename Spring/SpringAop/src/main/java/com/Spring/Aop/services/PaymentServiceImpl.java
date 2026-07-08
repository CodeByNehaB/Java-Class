package com.Spring.Aop.services;

import com.Spring.Aop.services.PaymentService;
import org.springframework.aop.scope.ScopedProxyUtils;

public class PaymentServiceImpl implements PaymentService {

    public void makePayment(){
        System.out.println("Amount Debited");


        System.out.println("Amount Credited");
    }

}
