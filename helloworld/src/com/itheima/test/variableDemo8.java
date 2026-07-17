package com.itheima.test;

import java.util.Scanner;

public class variableDemo8 {
    static void main(String[] args) {
        //调出scanner
        Scanner sc = new Scanner(System.in);
        //定义身高
        System.out.println("请输入你的身高：(米)");
        double height = sc.nextDouble();
        System.out.println("你的身高是：" + height);
        //定义体重
        System.out.println("请输入你的体重：");
        double weight = sc.nextDouble();
        System.out.println("你的体重是：" + weight);
        //计算BMI
        double bmi = weight / (height * height);
        System.out.println("你的BMI是：" + bmi);
    }
}
