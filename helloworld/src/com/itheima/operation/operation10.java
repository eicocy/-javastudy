package com.itheima.operation;

import java.util.Scanner;

public class operation10 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个3位数：");
        int number = sc.nextInt();

        int ge = number %10;
        int shi = number / 10 % 10;
        int bai = number /100;
        int sum = ge + shi + bai;
        System.out.println("这个数的各位数字之和是：" + sum);

        boolean a = sum % 3 == 0;
        System.out.println("这个数的各位数字之和能被3整除吗？" + a);


    }
}
