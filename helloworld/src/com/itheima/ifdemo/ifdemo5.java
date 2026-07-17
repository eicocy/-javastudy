package com.itheima.ifdemo;

import java.util.Scanner;

public class ifdemo5 {
    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("请输入金额：");
        double price = sc.nextDouble();
        //饿了么价格
        double price1 = price *0.9;
        //美团价格
        System.out.println(price1);
        double price2 = 0;
        if (price >= 30) {
            price2 = price - 10;
        }else {
            price2 = price;
        }
        System.out.println(price2);
        if (price1 < price2) {
            System.out.println("饿了么更划算，最终价格为：" + price1);
        }else {
            System.out.println("美团更划算，最终价格为：" + price2);
        }



    }
}
