package com.risha.singleton;

import com.risha.access.A;

public class SubClass extends A {
    public SubClass(int num, String name) {
        super(num, name);
    }

    public static void main(String[] args) {
        SubClass obj= new SubClass(45, "rishaaa");
        int n = obj.num;
    }
}
