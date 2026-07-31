package com.itlong.oopextendstest6;

public class Shuoshi extends Student{

    public Shuoshi() {
    }

    public Shuoshi(String name, int age, String grade) {
        super(name, age, grade);
    }

    @Override
    public void study() {
        System.out.println("硕士生正在学习硕士内容。");
    }


    @Override
    public void sleep() {
        System.out.println("硕士生在豪华公寓睡觉");
    }
}
