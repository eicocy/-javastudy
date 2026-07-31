package com.itlong.test5;

import com.itlong.test5.Cats;

public class Test {


    public static void main(String[] args) {
        Cats c = new Cats("咪咪", "白色");

        System.out.println(c.getName() + " " + c.getColor());
        c.eat();
        c.catchMouse();
        c.drink();

        Dogs d = new Dogs("旺财", "黄色");
        System.out.println(d.getName() + " " + d.getColor());
        d.eat();
        d.lookHome();
        d.drink();

    }
}
