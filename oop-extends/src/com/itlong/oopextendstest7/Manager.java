package com.itlong.oopextendstest7;

public class Manager extends Person{

    public Manager() {
    }

    public Manager(String name, int age, double salary) {
        super(name, age, salary);
    }

    public void manage() {
        System.out.println("Manager is managing");
    }

    @Override
    public void eat() {
        super.eat();
    }
}
