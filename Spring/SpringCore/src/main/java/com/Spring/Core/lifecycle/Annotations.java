package com.Spring.Core.lifecycle;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

public class Annotations {


    @PostConstruct
    public void init(){
        System.out.println("Bean initialized with the help of annotations");
    }


    @PreDestroy
    public void destroy(){
        System.out.println("Bean destroy with the help of annotations");
    }
}
