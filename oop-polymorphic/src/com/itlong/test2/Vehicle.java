package com.itlong.test2;

public class Vehicle {

    private  String Brand;
    private double Speed;

    public Vehicle() {
    }

    public Vehicle(String brand, double speed) {
        Brand = brand;
        Speed = speed;
    }

    public String getBrand() {
        return Brand;
    }

    public void setBrand(String brand) {
        Brand = brand;
    }

    public double getSpeed() {
        return Speed;
    }

    public void setSpeed(double speed) {
        Speed = speed;
    }


    public void move (){
        System.out.println(Brand + "的交通工具"+ Speed + "kd/h的速度移动");
    }


}
