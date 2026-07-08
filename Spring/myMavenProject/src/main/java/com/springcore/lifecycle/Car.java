package com.springcore.lifecycle;

//implementing bean lifecycle using interface - Initializing Bean or DisposableBean

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class Car implements InitializingBean , DisposableBean {
    private double price;

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public Car(double price) {
        this.price = price;
    }

    public Car(){
        super();
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Car{");
        sb.append("price=").append(price);
        sb.append('}');
        return sb.toString();
    }


    @Override
    public void afterPropertiesSet() throws Exception {
        //init
        System.out.println("going for buying: init");
    }

    @Override
    public void destroy() throws Exception {
        System.out.println("it done : destroy");
    }
}
