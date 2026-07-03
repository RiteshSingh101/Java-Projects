package org.payroll.P1;


public class Demo1 {
    protected String model_name;
    protected int Price;

    public Demo1(String model_name,int Price){
        this.model_name = model_name;
        this.Price = Price;
    }

    public void display(){
        System.out.println(model_name);
        System.out.println(Price);
    }
}
