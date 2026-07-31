package com.itlong.test2;

import com.itlong.test2.Person;

public class Test {
    public static void main(String[] args) {

        Person p = new Person("小惠惠", 20, "男");
        System.out.println(p.getName() + " " + p.getAge() + " " + p.getGender());

        Bicycle b = new Bicycle("飞鸽",5);
        p.drive(b);

        Car c = new Car("宝马", 100);
        p.drive(c);

    }
}
