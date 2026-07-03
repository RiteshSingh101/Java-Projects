package org.payroll.School;

public interface abc {
    void a();
}

class xyz implements abc{
    public void a(){
        System.out.println("hello");
    }

    public static void main(String[] args) {
        abc a1 = new xyz();
    }
}
