package com.fullstack.Learning_OOPS;

public class OOPS_Main_Class {
    static void main() {
    Student student=new Student(29,"Javed",22);
    Student student2=new Student(29,"Javed");
//    student.age=28;
//    student.name="KD";
//    student.roll =1;

        student2.markAttend();
        student2.print();
    }
}
