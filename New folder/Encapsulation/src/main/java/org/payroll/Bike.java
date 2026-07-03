package org.payroll;

public class Bike {
    int price;
    String color;
   void  Honda(int price, String color){
       this.price = price;
       this.color = color;
   }
   void Honda(String color, int price){
       this.color = color;
       this.price = price;
   }

   void Display(){
       System.out.println("Color: " + color);
       System.out.println("Price: " + price);
   }
}
