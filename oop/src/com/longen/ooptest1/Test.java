package com.longen.ooptest1;

public class Test {
    public static void main(String[] args) {

        //创建了一个对象，管理一只小狗的信息
        Dog d1 = new Dog();
        d1.name = "小白";
        d1.age = 2;
        d1.weight = 3.5;
        d1.color = "白色";

        //获取第一只小狗的信息
        System.out.println(d1.name);
        System.out.println(d1.age);

        System.out.println(d1.weight);
        System.out.println(d1.color);

        //创建第二个对象，管理第二支小狗的信息
        Dog d2 = new Dog();
        d2.name = "小黑";
        d2.age = 1;
        d2.weight = 2.5;
        d2.color = "黑色";
        System.out.println(d2.name);
        System.out.println(d2.age);
        System.out.println(d2.weight);
        System.out.println(d2.color);
    }
}
