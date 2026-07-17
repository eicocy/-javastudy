package com.itheima.operation;

import java.util.Scanner;

public class operation9 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入你的身高：");
        double a = sc.nextDouble();
        System.out.println("请输入你朋友的身高：");
        double b = sc.nextDouble();

        //比较
        boolean result = a >= b;
        System.out.println("你的身高大于或等于你朋友的身高吗？" + result);
    }
}

