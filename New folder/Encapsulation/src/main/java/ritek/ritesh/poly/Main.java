package ritek.ritesh.poly;

public class Main {
    public static void main(String[] args){
        Car c1 = new Car();
        c1.Porsh911("Porsche 911", "Black");
        c1.display();

        System.out.println("---------------------");

        Bike b2 = new Bike();
        b2.start();

        Bike b1 = new HondaCity();
        b1.start();
    }
}
