package com.risha.properties.inheritance;

public class Box {
    double l;
    double h;
    double w;


    static void greeting() {
        System.out.println("Hey, I am in Box class. Greetings!");
    }

    public double getL() {
        return l;
    }

    Box(){
        this.h =-1;
        this.l=-1;
        this.w=-1;
    }
    Box(double side){
        //super(); object Class
        this.w=side;
        this.l=side;
        this.h=side;
    }
    Box(double l, double h, double w){
        this.l=l;
        this.h=h;
        this.w=w;
    }
    Box(Box old){
        this.h= old.h;
        this.l= old.l;
        this.w=old.w;
    }
    public void information(){
        System.out.println("Running the box");
    }
}
