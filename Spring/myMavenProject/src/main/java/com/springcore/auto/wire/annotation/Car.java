package com.springcore.auto.wire.annotation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;


public class Car {

    @Autowired
   @Qualifier("dieselEngine")
    private Engine1 engine1;
   /* private Engine engine; */// object of another class



    public void drive() {
        System.out.println(engine1.start());
    }
}
