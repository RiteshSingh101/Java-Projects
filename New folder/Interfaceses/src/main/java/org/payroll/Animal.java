package org.payroll;

public interface Animal {
  void eat();
  void sleep();
  public static final int a = 100;

    static void Info(){
        System.out.println("This is Animal park");
    }

    // concrete method
    public default void run(){
        this.eat();
        System.out.println("This method is running");
    }
}
