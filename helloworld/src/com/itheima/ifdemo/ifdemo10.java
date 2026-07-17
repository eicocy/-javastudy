package com.itheima.ifdemo;

import java.util.Scanner;

public class ifdemo10 {
    static void main(String[] args) {
        //判断输出的a，b，c组成的是否是三角形或者其他三角形
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入a的值：");
        int a = sc.nextInt();
        System.out.println("请输入b的值：");
        int b = sc.nextInt();
        System.out.println("请输入c的值：");
        int c = sc.nextInt();
        if (a + b > c && a + c > b && b + c > a) {
            if (a == b || b == c || a == c) {
                System.out.println("是等腰三角形");
            } else if (a == b && b == c) {
                System.out.println("是等边三角形");
            } else if (a * a + b * b == c * c || a * a + c * c == b * b || b * b + c * c == a * a) {
                System.out.println("是直角三角形");
            } else {
                System.out.println("是其他三角形");
            }
        }
    }
}

