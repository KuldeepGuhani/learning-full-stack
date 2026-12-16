package com.fullstack.Learning_OOPS;

public class Inheritance {

    static void main() {
//        EngineringStudent engineringStudent=new EngineringStudent();
//        engineringStudent.markAttendance();
//        engineringStudent.attendLab();

        MedicalTeacher medicalTeacher=new MedicalTeacher("KD",23,4,"IIT");
        medicalTeacher.print();
    }


}

class Teacher{
    String name;
    int age;
    int x;

    Teacher(String name,int age,int x){
        this.name=name;
        this.age=age;
        this.x=x;

    }

}

class MedicalTeacher extends Teacher {
    String college;
    int x;

    MedicalTeacher(String name, int age, int x, String college) {
        super(name, age, x);
        this.college = college;
    }

    void print() {
        System.out.println(college + ", " + name + ", " + super.age + ", " + super.x);
    }
}

//Inheritance Code:
class Students{
    int age;
    String name;

    void markAttendance(){
        System.out.println("present");
    }
}

class EngineringStudent extends Students{
    void attendLab(){
        System.out.println("lab attended");
    }
}