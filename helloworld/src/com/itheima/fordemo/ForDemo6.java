package com.itheima.fordemo;

import java.util.Scanner;

public class ForDemo6 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入第一个数字:");
        int num1 = sc.nextInt();
        System.out.println("请输入第二个数字:");
        int num2 = sc.nextInt();

        int max = num1 > num2 ? num1:num2;
        int min = num1 < num2 ? num1:num2;

        System.out.println(min);
        System.out.println(max);

        int sum = 0;

        for(int i = min; i <= max; i++){
            if (i % 3 == 0 && i % 5 ==0){
            sum ++;}

        }
        if (sum > 0){
        System.out.println("能被3和5整除的数有："+ sum +"个");}
        else {
        System.out.println("没有能被3和5整除的数");}
    }
}
