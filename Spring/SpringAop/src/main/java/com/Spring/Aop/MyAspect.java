package com.Spring.Aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Around;

@Aspect
public class MyAspect {

    @Before("execution(* com.Spring.Aop.services.PaymentService.makePayment(..))")
    public void printBefore() {
        System.out.println("Payment started");
    }

    @After("execution(* com.Spring.Aop.services.PaymentService.makePayment(..))")
    public void printAfter() {
        System.out.println("Payment completed");
    }

    @Around("execution(* com.Spring.Aop.services.PaymentService.makePayment(..))")
    public Object printAround(ProceedingJoinPoint pjp) throws Throwable {

        System.out.println("Before (Around)");

        Object result = pjp.proceed(); // calls actual method

        System.out.println("After (Around)");

        return result;
    }
}
