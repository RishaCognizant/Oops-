package com.risha.staticExamples;

public class Main {
    public static void main(String[] args) {
        Human risha= new Human(22, "Risha K", 13000, false);
        Human satish= new Human(22, "Satish Vats", 31000, false);
        System.out.println(risha.name);
//        System.out.println(risha.population);
//        System.out.println(satish.population);
        //Static belongs to class not to object
        System.out.println(Human.population);
        System.out.println(Human.population);
        fun();
    }
    //it is static and it's not dependent on objects
    static void fun(){
    //    greeting();//you cant use this because it requires an instance
        //but the function you are using it in does not depend on instances

        //you can not access non static stuff without referencing their instances in
        // a static context

        //hence, here i am referencing it.
        Main obj= new Main();
        obj.greeting();
    }
    //add static, we know that something which is not static, belongs to an object
    void greeting(){
        System.out.println("Hellooo static");
    }
}
