package com.itlong.oopextendstest6;

import com.itlong.oopextendstest4.Phone;

public class Person {
    String name;
    int age;

    public Person(){};


    public Person(String name,int age){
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

    public void eat(){
        System.out.println("人正在吃");
    }

    public void sleep(){
        System.out.println("人正在睡");
    }
}
