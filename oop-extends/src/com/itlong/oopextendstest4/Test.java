package com.itlong.oopextendstest4;

public class Test {

    public static void main(String[] args) {



        Phone p = new Phone();
        p.name = "小米";
        p.price = 4999;

        double payment = p.payment();
        System.out.println("The payment for " + p.name + " is " + payment);


        Laptop lp = new Laptop();
        lp.name = "联想";
        lp.price = 10000;
        double payment2 = lp.payment();
        System.out.println("The payment for " + lp.name + " is " + payment2);
    }



}
