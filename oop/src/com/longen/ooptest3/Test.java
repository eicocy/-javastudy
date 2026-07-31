package com.longen.ooptest3;

public class Test {
    public static void main(String[] args) {
        Phone p1 = new Phone();
        p1.brand = "HUAWEI";
        p1.color = "black";
        p1.price = 999.99;

        System.out.println(p1.brand + " " + p1.color + " " + p1.price);
    }
}
