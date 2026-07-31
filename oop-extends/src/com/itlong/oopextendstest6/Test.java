package com.itlong.oopextendstest6;

public class Test {


    public static void main(String[] args) {

        Benke bk = new Benke("小油条",18,"本科大一");

        System.out.println(bk.getName() + " " + bk.getAge() + " " + bk.getGrade());

        bk.study();
        bk.sleep();
        bk.eat();


    }
}
