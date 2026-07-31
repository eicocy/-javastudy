package com.itlong.test4;

public class Test {
    public static void main(String[] args) {
        Person person = new Person("Tom", 18);
        System.out.println(person.getName() + " " + person.getAge());
        Dogs dogs = new Dogs("小花", "白色");
        System.out.println(dogs.getName() + " " + dogs.getColor());
        dogs.eat("骨头");
        dogs.lookHome();
        Cats cats = new Cats("小咪", "黑色");
        cats.eat("鱼");
        cats.catchMouse();
    }
}
