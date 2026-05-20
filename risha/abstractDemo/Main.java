package com.risha.abstractDemo;

public class Main {
    public static void main(String[] args) {
        Son son = new Son(30);
        son.career();

        son.normal();


//Although abstract classes cannot be used to instantiate objects, they can be used to create object references,
//because Java’s approach to run-time polymorphism is implemented through the use of superclass references.
        Parent daughter = new Daughter(28);
        daughter.career();

        Parent.hello();
//        Parent mom = new Parent(45);//We cant create object of an abstract class
    }
}
