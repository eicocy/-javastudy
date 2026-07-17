package com.itheima.loopwhile;

import java.util.Scanner;

public class whiledemo4 {
    static void main(String[] args) {
        //给定一个整数n，计算所有位数之和，若n为复数，先取绝对值
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个整数：");
        long n = sc.nextInt();
        if(n<0){
            n = -n;
        }
        long sum = 0;

        while (n != 0){
            sum =sum +  n % 10;

            n /= 10;
        }
        System.out.println("所有位数之和为：" + sum);




    }


}

