package com.risha.properties.inheritance;

public class main {
    public static void main(String[] args) {
        Box box= new Box();
        Box box1= new Box(4.6, 7.9,9.9);
        //Box box2= new Box(box1);
        //System.out.println(box2.l + " " + box2.h+ " "+ box2.w);
//        BoxWeight box3= new BoxWeight();
//        BoxWeight box4= new BoxWeight(2, 3, 4, 8);
//        System.out.println(box4.h + " " + box3.weight);

        //        Box box5 = new BoxWeight(2, 3, 4, 8);
//        System.out.println(box5.w);

        // there are many variables in both parent and child classes
        // you are given access to variables that are in the ref type i.e. BoxWeight
        // hence, you should have access to weight variable
        // this also means, that the ones you are trying to access should be initialised
        // but here, when the obj itself is of type parent class, how will you call the constructor of child class
        // this is why error
//        BoxWeight box6 = new Box(2, 3, 4);
//        System.out.println(box6);
//        BoxPrice box= new BoxPrice(5, 8, 200);
        //box1.greeting(); //as the greeting is static method, by convention we should use Box.greeting();
        // i.e. className.greeting()
        // static method can be inherited but can not be overridden.
        // Overriding depends on objects, Static does not depends on objects. Hence, static method can not be overridden.
        Box box3= new BoxWeight();
        box3.greeting();

    }
}
