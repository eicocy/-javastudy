package com.itheima.switchdemo;

import java.util.Scanner;

public class switchdemo1 {
    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("请输入今天的星期数：");
        int week = sc.nextInt();

        //利用switch完成减肥活动
        switch (week){
            case 1:
                System.out.println("今天是星期一，减肥活动：跑步");
                break;
            case 2:
                System.out.println("今天是星期二，减肥活动：游泳");
                break;
            case 3:
                System.out.println("今天是星期三，减肥活动：瑜伽");
                break;
            case 4:
                System.out.println("今天是星期四，减肥活动：爬山");
                break;
            case 5:
                System.out.println("今天是星期五，减肥活动：打篮球");
                break;
            case 6:
                System.out.println("今天是星期六，减肥活动：爬山");
                break;
            case 7:
                System.out.println("今天是星期日，减肥活动：休息");
                break;
            default:
                System.out.println("输入的星期数有误");
                break;
        }

    }
}
