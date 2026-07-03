package org.payroll.P2;

import org.payroll.P1.Demo1;

public class Demo2 extends Demo1{
    public Demo2(){
        super("Samsung",40000);
    }
    public static void main(String[] args) {
       Demo2 d2 = new Demo2();
       d2.display();
    }
}
