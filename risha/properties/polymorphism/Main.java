package com.risha.properties.polymorphism;


public class Main {
    public static void main(String[] args) {
        Shapes shape=new Shapes();
        Circle circle=new Circle();
        Square square= new Square();
        shape.area();
        circle.area();
        square.area();
        Shapes square2= new Square();
        square2.area(); //why?
        //Parent obj=new Child(); Here, Which method will be called depends on Child(); This is known as upcasting
        //Entire thing known as overriding and how it works.
        // Object type(Child() here) defines which one to run and reference type(Parent here) defines which one to access.
        // How Java determines this? -Dynamic method dispatch
    }
}
