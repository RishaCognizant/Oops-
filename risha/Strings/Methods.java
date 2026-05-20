package com.risha.Strings;
import java.util.*;
public class Methods {
    public static void main(String[] args) {
        String name = "Risha Gupta Hello World";
        System.out.println(Arrays.toString(name.toCharArray()));
        System.out.println(name.toLowerCase());
        System.out.println(name);
        System.out.println(name.indexOf('a'));
        System.out.println("     Risha   ".strip());
        System.out.println(Arrays.toString(name.split(" ")));
    }
}
