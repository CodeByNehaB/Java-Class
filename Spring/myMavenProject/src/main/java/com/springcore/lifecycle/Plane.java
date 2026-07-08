package com.springcore.lifecycle;


import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

//Implementing bean lifecycle using Annotations - @PostConstruct , @preDestroy
public class Plane {

    private String subject;

    public Plane(String subject) {
        this.subject = subject;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public Plane(){
        super();
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Plane{");
        sb.append("subject='").append(subject).append('\'');
        sb.append('}');
        return sb.toString();
    }
     @PostConstruct
    public void start(){
        System.out.println("Starting method");
    }

    @PreDestroy
    public void end(){
        System.out.println("Ending Method");
    }
}
