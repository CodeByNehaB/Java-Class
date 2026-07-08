package com.springcore.CI;

public class Person {
    private String name;   // attribute of name of the person
    private int id;    // attribute of the id of the person

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Person{");
        sb.append("name='").append(name).append('\'');
        sb.append(", id=").append(id);
        sb.append('}');
        return this.name + " : " + this.id;
    }

    public Person(String name, int id){
        this.name= name;
        this.id = id;

    }



}
