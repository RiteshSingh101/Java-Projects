package org.payroll.Devices;

public class Main {
    public static void main(String[] args) {
        Smartphone s1 = new Smartphone();
        s1.takephoto();
        s1.takevidio();
        s1.makeCall("1234567890");
        s1.endCall();
        s1.play();
        s1.stop();
    }
}
