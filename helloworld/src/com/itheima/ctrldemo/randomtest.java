package com.itheima.ctrldemo;

import java.util.Random;
import java.util.Scanner;

public class randomtest {
    static void main(String[] args) {
        Random r = new Random();
        int num = r.nextInt(5);
        System.out.println(num);
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入你的猜测:");
        int guess = sc.nextInt();
        while (true) {
            if (guess == num) {
                System.out.println("恭喜你猜对了");
                break;
            } else {
                System.out.println("你猜错了,请重猜");
                guess = sc.nextInt();
                continue;
            }


        }
    }
}