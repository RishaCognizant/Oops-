package com.risha.Streams;

import java.util.Arrays;
import java.util.List;

public class Streams {
    public static void main(String[] args) {
        List<Integer> list= Arrays.asList(4, 5, 6, 2, 7, 3);
        int sum=0;
        for(int n: list){
            if(n%2==0){
                n=n*2;
                sum+=n;
            }
        }
        System.out.println(sum);
        //System.out.println(list);
        //list.forEach(n-> System.out.println(n));
        Stream<Integer> s1= list.stream();
        s1.forEach(n-> System.out.println(n));
        s1.forEach(n-> System.out.println(n));
        //Stream<Integer> s2= s1.stream();
        Stream<Integer> s2= s1.forEach(n->n%2==0);
        s2.forEach(n-> System.out.println(n));
        Stream<Integer> s3= s2.map(n->n*2);
        s3.forEach(n-> System.out.println(n));
        int result= s3.reduce(30, (c,e)->c+e);
        System.out.println(result);

        //or
//        int result= list.stream().filter(n->n%2==0).msap(n->n*2).reduce(0, (c,e)->c+e);
//        System.out.println(result);
        //sort
//        Stream<Integer> sortedValues=list.stream().filter(n->n%2==0).sorted();
//        sortedValues.forEach(n-> System.out.println(n));

    }
}
