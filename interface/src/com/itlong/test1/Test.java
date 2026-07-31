package com.itlong.test1;

import javax.xml.transform.Source;

public class Test {
    public static void main(String[] args) {
        Frog f = new Frog("小青青","绿色");
        System.out.println(f.getName()+" "+f.getColor());
        f.eat();
        f.swim();
        Rabbit r = new Rabbit("小兔子","白色");
        System.out.println(r.getName()+" "+r.getColor());
        r.eat();

    }



}
