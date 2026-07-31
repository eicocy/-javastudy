package com.longen.finaltest;

public class circle {
    //属性
    private double radius;
    private final double PI = 3.14;
    //构造方法
    public circle(double radius) {
        this.radius = radius;
    }
    //get/set
    //获取PI
    public double getPI() {
        return PI;
    }

    //获取半径
    public double getRadius() {
        return radius;
    }
    public double getArea() {
        return PI * radius * radius;
    }

    public double getCircumference() {
        return 2 * PI * radius;
    }

    //行为
    public void printArea() {
        System.out.println("The area of the circle is: " + getArea());
    }

}
