package com.risha.interfaces;

public interface Media {
    void start();
    void stop();
    //old interface vs new interface
    default void playNext(){
        System.out.println("Playing next song");
    }
}
