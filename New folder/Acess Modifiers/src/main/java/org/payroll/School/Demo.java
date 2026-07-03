package org.payroll.School;


public class Demo extends Demo1{
    public void Person(){
        System.out.println("Ok i will override you");
    }

    public static void main(String[] args) {
        Demo d1 = new Demo();
        d1.Person();
    }
}
