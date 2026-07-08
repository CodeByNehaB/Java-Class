package com.springcore.ref;

import java.sql.SQLOutput;

public class A {
        private int x;  // attribute of A class
        private B ob;  // reference attribute of B class

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public B getOb() {
        return ob;
    }

    public void setOb(B ob) {
        this.ob = ob;
    }

    public A(int x, B ob) {
        this.x = x;
        this.ob = ob;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("A{");
        sb.append("x=").append(x);
        sb.append(", ob=").append(ob);
        sb.append('}');
        return sb.toString();
    }

    //default constructure
   public  A(){
       System.out.println("Default constructore called");
   }

}
