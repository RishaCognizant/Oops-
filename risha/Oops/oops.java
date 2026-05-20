import java.util.*;
public class oops {
    public static void main(String[] args) {
        //store 5 roll numbers
        int numbers[]= new int[5];
        //store 5 names
        String names[]= new String[5];
        //data of 5 students:(roll, name, marks)
        int rno[]= new int[5];
        String name[] = new String[5];
        float marks[] = new float[5];
        Student students[]= new Student[5];  //my own data type
        Student chahat; //risha is (object or instance of class) or risha is a reference-variable of datatype Student. It is just a declaration(in stack memory and it is pointing to null) not creation.
        chahat= new Student(); // creating an object(in heap memory) using new. new operator dynamically allocates the memory at run time and return a reference to it(to risha variable).
        Student risha= new Student(15, "Risha", 92.8f);
//        risha.rno= 01;
//        risha.name= "Gupta";
//        risha.marks=88.5f;
        System.out.println(chahat.rno);
        System.out.println(chahat.name);
        System.out.println(chahat.marks);
        chahat.changename("Priyansh");
        chahat.greeting();
        System.out.println(risha.rno);
        System.out.println(risha.name);
        System.out.println(risha.marks);
        risha.changename("rysha");
        risha.greeting();
        Student random= new Student(risha);
        System.out.println(random.name);

        Student random2= new Student();
        System.out.println(random2.name);

        Student one = new Student();
        Student two= one;

        one.name="Something something";
        System.out.println(two.name);
    }
}
//creating class-named group of props and func or Template or logical construct
class Student{
    int rno;
    String name= "Risha";
    float marks;
    //we need a way to add the values of the above properties object by object
    //we need one word to access every object. That is "this" keyword
    void changename(String newName){
        this.name = newName;
    }
    void greeting(){
        System.out.println("Hello! My name is " + this.name);
    }
    Student(Student other){
        this.name= other.name;
        this.rno=other.rno;
        this.marks= other.marks;
    }
    //    Student(){//A constructor is a special fuction that creates an object // return type is class itself and it's going to create object of type this class.
//        this.rno= 13;
//        this.name = "Risha";
//        this.marks= 90.2f;
//    }
    //We can call a constructor from a another constructor as well, lets see
    Student(){
        //this is how you calla constructor from another constructor
        //internally: new Student(13, "default persom", 100.0f);
        this(13, "default persom", 100.0f);
    }
    //Student arpit= new student(17, "Arpit", 89.7f);
    //here this will be replaced with arpit(reference variable) or current object.
    Student(int roll, String name, float marks){
        //this.rno = rno;  //like risha.rno=rno(rno that is passed over here)
        this.rno=roll;
        this.name = name;
        this.marks=marks;
    }
}