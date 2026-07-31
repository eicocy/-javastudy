package com.longen.ooptest10;

public class Student {
        private String name;
        private int age;


        //


    public Student() {

    }

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    //行为
    public void study() {
        System.out.println(name + "学生正在学习");
    }
    public void eat() {
        System.out.println(name + "学生正在吃饭");
    }
    public void sleep() {
        System.out.println(name + "学生正在睡觉");
    }
}
