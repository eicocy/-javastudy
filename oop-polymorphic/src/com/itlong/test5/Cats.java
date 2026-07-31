package com.itlong.test5;

public class Cats extends Animal {
    public Cats() {
    }
    public Cats(String name, String color) {
        super(name, color);
    }


    public void catchMouse() {
        System.out.println("猫抓老鼠");
    }


    @Override
    public void eat() {
        System.out.println("猫吃鱼");
    }
}
