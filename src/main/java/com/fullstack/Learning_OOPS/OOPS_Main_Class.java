package com.fullstack.Learning_OOPS;

public class OOPS_Main_Class {
    static void main() {
//    Student student=new Student(29,"Javed",22);
//    Student student2=new Student(29,"Javed");
//    student.age=28;
//    student.name="KD";
//    student.roll =1;

//        student2.markAttend();
//        student2.print();

        //callbyreference and callby value examples:
//        int x=4;
//        int y=5;
//        System.out.println("x: "+ x +" y: "+y);  //make new space and point it to x=4 and y=5.
//        addTen(x,y);
//        System.out.println("x: "+ x +" y: "+y);
//
//        CallBy_ReferenceandValue c=new CallBy_ReferenceandValue(4,5);
////        System.out.println("x: "+ c.x +" y: "+c.y);  //make new space and point it to x=4 and y=5.
////        addTen(c);
////        System.out.println("x: "+ c.x +" y: "+c.y);// c and referenceandValue pointing to same object. and it's referenceandValue gone by gc.
//
//        //shallow copy and deep copy.
//        CallBy_ReferenceandValue shallowcopy=c;
//        CallBy_ReferenceandValue deepcopy=new CallBy_ReferenceandValue(c);
//        System.out.println("Shallow: "+shallowcopy.x);
//        System.out.println("Deep Copy :"+ deepcopy.x);

        //static and final:
//        StaticAndFinal staticAndFinal=new StaticAndFinal(20);
////        //StaticAndFinal.college="IIT";
////        System.out.println(" Call by Object : "+staticAndFinal.age+", "+staticAndFinal.college);
////        System.out.println(StaticAndFinal.college);
//
//        System.out.println(staticAndFinal.PI);
//

//        Encapsulation encapsulation=new Encapsulation("PNB",23,3);
//        System.out.println(encapsulation.getBankAccount()+", "+encapsulation.getAge());
//
       }

    static void addTen(CallBy_ReferenceandValue referenceandValue){ //here it will also make new object but it's pointing to same object so that if it's gone after doing this it will also pointing to same objects that's why it's adding value to first one creating object ok.
        referenceandValue.x=referenceandValue.x+10;
        referenceandValue.y=referenceandValue.y+10;
    }
    static void addTen(int x,int y){ //when reach here it will also make new space and point it to x=4 and y=5 and when out from this function then value is vanished/gone because they are function scoped and again shows x=4 and x=5
        x=x+10;
        y=y+15;
    }

}
