package com.Spring.Core.lifecycle;

public class HelloWorld {

    public  void init(){
        System.out.println("Bean initialization method using xml");
    }

    public void destroy(){
        System.out.println("Bean destroyed using xml file");
    }
}
