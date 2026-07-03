package ritek.ritesh.poly;

public class Car {
    String model;
    String color;
    int price;

    void Porsh911(String model, String color){
        this.model = model;
        this.color = color;
    }

    void Porsh911(String model,String color,int price){
        this.model = model;
        this.color = color;
        this.price = price;
    }


    void display(){
        System.out.println("Model name: " + model);
        System.out.println("Color: " + color);
        System.out.println("price: " + price);
    }

}
