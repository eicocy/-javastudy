package com.itlong.test4;

public class Cats extends Pets {
    public Cats() {
    }


    public Cats(String name, String color) {
        super(name, color);
    }

    @Override
    public void eat(String something) {
        System.out.println("名字叫"+ this.name + "的小猫正在吃" + something);
    }

    public void catchMouse(){
        System.out.println("名字叫"+ this.name + "的小猫正在抓老鼠");
    }

}
