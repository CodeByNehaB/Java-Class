package com.springcore.ref;

public class B {
    private int y;  // attribute of B class


    public B(int y){
        super();
        this.y =y;
    }

    // default constructore
    public B(){
        super();

    }

    public int getY(){
        return y;
    }

    public void setY(int y){
        this.y = y;

    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("B{");
        sb.append("y=").append(y);
        sb.append('}');
        return sb.toString();
    }
}
