package com.longen.ooptest4;

public class Test {

    public static void main(String[] args) {
        //创建老师的对象

        Teacher t = new Teacher();
        t.name = "阿伟";
        t.age = 18;
        System.out.println(t.name + " " + t.age);
        t.teach();
        t.eat();
        t.sleep();
    }
}
