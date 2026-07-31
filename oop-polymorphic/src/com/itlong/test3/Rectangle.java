package com.itlong.test3;

// 原有代码：Rectangle 没有继承任何父类，无法体现多态
// public class Rectangle {
//     private double length;
//     private double width;
//     public Rectangle(double length, double width) {
//         this.length = length;
//         this.width = width;
//     }
//     public Rectangle() {}
//     public double getLength() { return length; }
//     public void setLength(double length) { this.length = length; }
//     public double getWidth() { return width; }
//     public void setWidth(double width) { this.width = width; }
// }

// 正确做法：继承 Shape 父类，实现计算周长和面积的方法
public class Rectangle extends Shape {
    private double length;
    private double width;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    public Rectangle() {
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    // 计算周长：(长+宽)*2
    @Override
    public double getPerimeter() {
        return 2 * (length + width);
    }

    // 计算面积：长*宽
    @Override
    public double getArea() {
        return length * width;
    }
}
