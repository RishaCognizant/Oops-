package com.risha.access;

public class SubClass extends A{
    public SubClass(int num, String name) {
        super(num, name);
    }

    public static void main(String[] args) {
        SubClass obj = new SubClass(45, "Risha");
        int n= obj.num; // protected can be accessed in the sub class of the same package
        System.out.println(obj instanceof A);
    }
}
