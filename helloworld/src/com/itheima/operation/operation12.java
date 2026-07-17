package com.itheima.operation;

import java.util.Scanner;

public class operation12 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //键盘录入一个整数，判断这个数字是否不在1-10之间
        System.out.println("请输入一个整数：");
        int num = sc.nextInt();
        boolean result1 = num <= 1 | num >= 10;
        System.out.println(result1);
    }
}
