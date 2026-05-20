package com.risha.Oops;
import java.util.*;
public class oops2 {
    public static void main(String[] args) {
        int a = 10;
        int b= 20;
        Integer num = 45; //or Integer num= new Integer(45); like this
        swap(a, b);
        System.out.println(a + " "+ b); // not gonna swap, because primitive data type in java is pass by value not pass by reference.
        //swapping happened inside that function(in that scope only) not in actual one.
        Integer c = 10;
        Integer d = 20;
        swap2(c, d);
        System.out.println(c + " "+ d); // Still not swap because Integer class belongs to final class.

        final A Risha = new A("Risha k");
        Risha.name="other name";
        //When a non primitive is final, you cannot reassign it.
        //Risha= new A("new object");
        //A obj;
        //for(int i = 0; i<10000000; i++){
        //    obj = new A("Random name");
        //}
        A obj= new A("Rajkjokk");
        System.out.println(obj);
    }

    static void swap(int a, int b){
        int temp= a;
        a = b;
        b = temp;
    }
    static void swap2(Integer a, Integer b) {
        Integer temp = a;
        a = b;
        b = temp;
    }
}
class A{
    final int num= 10;
    String name;
    public A(String name){
        this.name= name;
    }
//    @override
//    protected void finalize() throws Throwable{
//        System.out.println("Object is destroyed");
//    }
}