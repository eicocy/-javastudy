package com.longen.ooptest5;

public class Test {
    public static void main(String[] args) {
        Chef c = new Chef();
        c.name = "张三";
        c.age = 38;
        c.cooklevel = 10;

        System.out.println(c.name + " " + c.age + " " + c.cooklevel);

        c.cooking();
    }





}
