package com.fullstack.Learning_OOPS;

public class StaticAndFinal {
    int age;
    static String college;
    final double PI=3.14;//constants because final

    StaticAndFinal(int age){
        this.age=age;
    }

    static {
        college="NIT";
    }



}
