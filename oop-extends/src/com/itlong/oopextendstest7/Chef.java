package com.itlong.oopextendstest7;

public class Chef extends Person{

    public Chef() {
    }

    public Chef(String name, int age, double salary) {
        super(name, age, salary);
    }

    public void cook() {
        System.out.println("Chef is cooking");
    }

    @Override
    public void eat() {
        super.eat();
    }
}
