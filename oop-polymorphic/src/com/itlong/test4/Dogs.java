package com.itlong.test4;

public class Dogs extends Pets {
    public Dogs() {
    }
    public Dogs(String name, String color) {
        super(name, color);
    }

    @Override
    public void eat(String something) {
        System.out.println("名字叫"+ this.name + "的狗正在吃" + something);
    }

    public void lookHome(){
        System.out.println("名字叫"+ this.name + "的狗正在看家");
    }

}
