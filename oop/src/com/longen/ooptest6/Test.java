package com.longen.ooptest6;

public class Test {

    public static void main(String[] args) {
        Worker w = new Worker();
        w.name = "张三";
        w.age = 18;
        w.workExperience = 10;
        System.out.println(w.name + " " + w.age + " " + w.workExperience);
        w.work();
    }
}
