package com.risha.interfaces;

public interface Engine {
    static final int PRICE = 78000; //interface variable must be static and final as it doesnt belong to any object.
    void start();
    void stop();
    void acc();
}
