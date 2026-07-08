package com.springcore.lifecycle;
//implementing  bean lifecycle using xml file
public class Bike {
    private double price;

    public void setPrice(double price) {
        System.out.println("Setting property ");
        this.price = price;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Bike{");
        sb.append("price=").append(price);
        sb.append('}');
        return sb.toString();
    }

    public Bike(double price) {
        this.price = price;
    }

    public Bike(){
        super();
    }

    //init method
    public void init(){
        System.out.println("Inside the initialization");
    }
    public void destroy(){
        System.out.println("Outside the destroy");
    }
}
