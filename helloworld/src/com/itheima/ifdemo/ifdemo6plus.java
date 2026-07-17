package com.itheima.ifdemo;

import java.util.Scanner;

public class ifdemo6plus {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //if不同打折数额
        System.out.println("请输入金额：");
        double price = sc.nextDouble();
        if (price >= 0 && price < 200) {
            System.out.println("打9折");
        } else if (price >= 200 && price < 500) {
            System.out.println("打8折");
        } else if (price >= 500 && price < 1000) {
            System.out.println("打7折");
        } else if (price >= 1000) {
            System.out.println("打6折");
        } else {
            System.out.println("输入错误");
        }
    }
}
