package com.fullstack.Learning_OOPS;

public class Student {
    // instance variables - have default values
    int age;
    String name;
    int roll;

    int x=4; // local variables -no default values
    //instance methods
    void markAttend(){
        System.out.println("Present Mam : "+name);
    }
    void print(){
        System.out.println("name "+name+", age: "+age+", roll: "+ roll);
    }

    //constructor - to create an object.
    public Student(){

    }

    public Student(int age,String name){
    this(age,name,0);
    }
    public Student(int age,String name,int roll){
//        age=aged;
//        name=named;
//        roll=rolld;
          this.age=age; // refer to current object
          this.name=name;
          this.roll=roll;
    }

}
