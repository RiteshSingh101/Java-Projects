package ritek.ritesh.poly;

abstract  class abc{
    abstract void start();
}
public class demo extends abc{
    public void start(){
        System.out.println("Hey this is your code");
    }

    public static void main(String[] args){
        demo d1 = new demo();
        d1.start();
    }
}

