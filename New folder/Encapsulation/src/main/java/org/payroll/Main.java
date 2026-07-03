package org.payroll;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Car c1 = new Car("Thar","Black",10000);

        c1.setColor("Blue");
        c1.setPrice(50000);

        System.out.println(c1.getColor() +" " + c1.getModel() + " " +c1.getPrice());
    }
}