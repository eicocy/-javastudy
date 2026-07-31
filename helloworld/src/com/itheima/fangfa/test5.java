package com.itheima.fangfa;

import java.util.Scanner;

public class test5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double num = scanner.nextDouble();
        if (num > 0 && num <= 1){
            small(num);
        }else if(num > 1 && num < 5){
            medium(num);
        }else if(num >= 5){
            large(num);
        }else{
            System.out.println("输入的数字不符合要求");
        }




    }
    public static void small(double num){
        System.out.println("按照首重1kg内计算运费为："+ 10 + "元");

    }

    public static void medium(double num){
        System.out.println("按照小于5kg计算的运费为："+ (10 + (2*(num-1))) + "元");
    }
    public static void large(double num){
        System.out.println("按照大于等于5kg计算的运费为："+ (10 + (1.5*(num-1))) + "元");
    }
}
