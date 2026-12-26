package com.fullstack.Learning_OOPS;

//holds data + behaviour together with in an object.
public class Encapsulation {

    private String bankAccount;
    private int age;
    private int roll;

    public Encapsulation(String bankAccount, int age, int roll) {
        this.bankAccount = bankAccount;
        this.age = age;
        this.roll = roll;
    }

    public int getAge(){
        return age;
    }
    public String getBankAccount(){
        return bankAccount;
    }

    public void setAge(){
        this.age=age;
    }

}
