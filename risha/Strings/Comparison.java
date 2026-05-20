package com.risha.Strings;
import java.util.*;
public class Comparison {
    public static void main(String[] args) {
        String a = "Risha";
        String b = "Risha";
        String c = a;
//        System.out.println(c == a);
        // ==
//        System.out.println(a == b);

        String name1 = new String("Risha");
        String name2 = new String("Risha");

        System.out.println(name1 == name2);

        System.out.println(name1.equals(name2));

    }
}
