package org.payroll.Test;

import org.payroll.School.Demo1;

public class Demo2 extends Demo1{

    public void Person1(){
        System.out.println("Ok I will override you from different package");
    }

    public static void main(String[] args) {
        Demo2 d1 = new Demo2();
        d1.Person1();
    }
}
