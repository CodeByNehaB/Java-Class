package com.springcore.sterotype;

import org.springframework.beans.factory.annotation.Value;

public class SpeLDemo {
    @Value("#{10+50}")
    private  int num;



    public int getNum() {
        return num;
    }

    public void setNum(int num) {
        this.num = num;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("SpeLDemo{");
        sb.append("num=").append(num);
        sb.append('}');
        return sb.toString();
    }

    public  void show(){
        System.out.println(num);
    }
}
