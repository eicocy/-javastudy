package com.itlong.test3;

// 原有代码：Circle 没有继承任何父类，且缺少计算周长和面积的方法
// public class Circle {
//     private double radius;
//     private double pi = 3.14;
//     public Circle(double radius, double pi) {
//         this.radius = radius;
//         this.pi = pi;
//     }
//     public Circle() {}
//     public double getPi() { return pi; }
//     public void setPi(double pi) { this.pi = pi; }
//     public double getRadius() { return radius; }
//     public void setRadius(double radius) { this.radius = radius; }
// }

// 正确做法：继承 Shape 父类，实现计算周长和面积的方法
public class Circle extends Shape {
    private double radius;
    private double pi = 3.14;

    public Circle(double radius, double pi) {
        this.radius = radius;
        this.pi = pi;
    }

    public Circle() {
    }

    public double getPi() {
        return pi;
    }

    public void setPi(double pi) {
        this.pi = pi;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    // 计算周长：2 * π * r
    @Override
    public double getPerimeter() {
        return 2 * pi * radius;
    }

    // 计算面积：π * r * r
    @Override
    public double getArea() {
        return pi * radius * radius;
    }
}
