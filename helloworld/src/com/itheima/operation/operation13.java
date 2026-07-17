package com.itheima.operation;

import java.util.Scanner;

public class operation13 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //请输入一个四位整数
        System.out.println("请输入一个四位整数：");
        int num = sc.nextInt();

        //判断num是不是回文数
        //1221对称性
        //数字拆分

        int ge = num % 10;
        int shi = num / 10 % 10;
        int bai = num / 100 % 10;
        int qian = num / 1000;
        boolean result = ge == qian && shi == bai;
        System.out.println(result);
    }
}
