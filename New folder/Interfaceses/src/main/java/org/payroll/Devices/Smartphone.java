package org.payroll.Devices;

public class Smartphone implements phone,camera,musicplayer{

    @Override
    public void takephoto() {
        System.out.println("take picture");
    }

    @Override
    public void takevidio() {
        System.out.println("take video");
    }

    @Override
    public void play() {
        System.out.println("play music");
    }

    @Override
    public void stop() {
        System.out.println("Stop music");
    }

    @Override
    public void makeCall(String num) {
        System.out.println("make a call " + num);
    }

    @Override
    public void endCall() {
        System.out.println("end call");
    }
}
