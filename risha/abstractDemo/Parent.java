package com.risha.abstractDemo;

public abstract class Parent {
    int age;
    final int VALUE;

    public Parent(int age) {
        this.age = age;
        VALUE = 32456789;
    }
    //There can be no objects of an abstract class.
    //abstract void health();
    //You cannot declare abstract constructors, or abstract static methods.
    //abstract Parent();
    //You can declare static methods in abstract class as well as normal constructor.

    static void hello(){
        System.out.println("hey");
    }

    void normal() {
        System.out.println("this is a normal method");
    }

    abstract void career();
    abstract void partner();
}
