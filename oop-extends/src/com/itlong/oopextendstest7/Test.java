package com.itlong.oopextendstest7;

public class Test {
    public static void main(String[] args) {
        Chef chef = new Chef("张三", 30, 5000);
        System.out.println(chef.getName() + " " + chef.getAge() + " " + chef.getSalary());
        chef.eat();
        chef.cook();
        Manager manager = new Manager("李四", 50, 7000);
        System.out.println(manager.getName() + " " + manager.getAge() + " " + manager.getSalary());
        manager.eat();
        manager.manage();

    }


}