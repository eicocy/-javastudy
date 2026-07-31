package com.itlong.test5;

public class Dogs extends Animal {
    public Dogs() {
    }
    public Dogs(String name, String color) {
        super(name, color);
    }

    public void lookHome() {
        System.out.println("狗看家");
    }



    @Override
    public void eat() {
        System.out.println("狗吃骨头");
    }
}
