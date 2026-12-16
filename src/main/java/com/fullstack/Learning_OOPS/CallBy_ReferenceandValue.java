package com.fullstack.Learning_OOPS;

public class CallBy_ReferenceandValue {

    int x;
    int y;

    CallBy_ReferenceandValue(int x,int y){
        this.x=x;
        this.y=y;
    }

    CallBy_ReferenceandValue(CallBy_ReferenceandValue r){
        this.x=r.x;
        this.y=r.y;
    }

}
