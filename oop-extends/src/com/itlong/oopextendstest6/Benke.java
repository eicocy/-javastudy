package com.itlong.oopextendstest6;

public class Benke extends Student{
    //私有化不写


    //空参构造
    //带全参构造


    public Benke() {
    }

    public Benke(String name, int age, String grade) {
        super(name, age, grade);
    }

    @Override
    public void study() {
        System.out.println("本科生正在学习本科内容。");
    }
}
