package com.itheima.ifdemo;

import java.util.Scanner;

public class ifdemo7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("请输入充值金额：");
        double rechargeAmount = sc.nextDouble();

        System.out.println("请输入当前余额：");
        double currentBalance = sc.nextDouble();

        if (rechargeAmount <= 0) {
            System.out.println("充值失败");
            return;
        }

        double giftAmount;

        if (rechargeAmount < 1000) {
            giftAmount = 200;
        } else if (rechargeAmount < 2000) {
            giftAmount = 500;
        } else if (rechargeAmount < 3000) {
            giftAmount = 700;
        } else if (rechargeAmount < 5000) {
            giftAmount = 1300;
        } else if (rechargeAmount < 10000) {
            giftAmount = 2500;
        } else if (rechargeAmount < 20000) {
            giftAmount = 5000;
        } else {
            giftAmount = 10000;
        }

        currentBalance = currentBalance + rechargeAmount + giftAmount;
        System.out.println("充值成功");
        System.out.println("充值后余额为：" + currentBalance);
    }
}
