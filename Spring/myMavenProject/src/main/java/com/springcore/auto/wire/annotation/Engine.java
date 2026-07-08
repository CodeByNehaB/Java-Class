package com.springcore.auto.wire.annotation;

public class Engine {
     // start method run
    public String start() {
        return "Engine started";
    }
}

interface Engine1 {
    String start();
}