package org.payroll.Test;

import org.payroll.Animal;
import org.payroll.Cat;
import org.payroll.Dog;
import org.payroll.Test.*;

public class Main {
    public static void main(String[] args) {
        Animal a1 = new Dog();
        a1.eat();
        a1.sleep();
        a1.run();
        System.out.println();

        System.out.println(Dog.a);
        System.out.println(Cat.a);
        System.out.println(Animal.a);


        Animal a2 = new Cat();
        a2.eat();
        a2.sleep();
        a2.run();

        Animal.Info();

    }
}
