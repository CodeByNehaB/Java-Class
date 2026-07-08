package com.Spring.Core.Annotations;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component // marks as a spring bean
public class User {

    @Value("1")
    private int id;

    @Value("Alice")
    private String name;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
