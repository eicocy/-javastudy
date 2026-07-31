package com.itlong.test4;

public class Pets {
    String name;
    String color;
    String something;//吃的东西

    public Pets() {
    }

    public Pets(String name, String color) {
        this.name = name;
        this.color = color;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void eat(String something){
        System.out.println(this.name+"正在吃"+something);
    }


}
