package com.longen.ooptest8;

public class Test {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.setName("zhangsan");
        s1.setAge(18);
        s1.setHeight(183);
        s1.setWeight(60);
        System.out.println(s1.getName() + " " + s1.getAge() + " " + s1.getHeight() + " " + s1.getWeight());
        s1.study();

        s1.setAge(s1.getAge() + 1);
        double newweight = s1.getWeight() + 10;
        s1.setWeight(newweight);
        System.out.println(s1.getName() + " " + s1.getAge() + " " + s1.getHeight() + " " + s1.getWeight());

        s1.setAge(s1.getAge() + 1);
        int newheight = s1.getHeight() + 2;
        s1.setHeight(newheight);
        double newWeight = s1.getWeight() - 3;
        s1.setWeight(newWeight);
        System.out.println(s1.getName() + " " + s1.getAge() + " " + s1.getHeight() + " " + s1.getWeight());




    }
}
