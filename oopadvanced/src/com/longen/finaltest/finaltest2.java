package com.longen.finaltest;

public class finaltest2 {


    public static void main(String[] args) {
    circle c = new circle(1.5);

        System.out.println(c.getPI());
        //获取半径
        System.out.println("The area of the circle is: " + c.getArea());
        System.out.println("The circumference of the circle is: " + c.getCircumference());
        System.out.println("The radius of the circle is: " + c.getRadius());

    }



}
