package com.springcore.auto.wire.annotation;

import org.springframework.stereotype.Component;

@Component("petrolEngine")
public class petrolEngine implements Engine1{

    @Override
    public String start() {
        return "Petrol engine started";
    }
}

@Component("dieselEngine") // address of the interface
class DiesalEngine implements Engine1{

    @Override
    public String start() {
      return "Diesal Engine started";
    }
}
