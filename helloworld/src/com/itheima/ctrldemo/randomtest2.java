package com.itheima.ctrldemo;

import java.util.Random;
import java.util.Scanner;

public class randomtest2 {

    static void main(String[] args) {
        Random r = new Random();
        int num = r.nextInt(5,101)+1;




        while (true) {
            Scanner sc = new Scanner(System.in);
            System.out.println("请输入你的猜测:");
            int guess = sc.nextInt();

            if (guess > num) {
                System.out.println("太大了");
            } else if (guess < num) {
                System.out.println("太小了");
            } else {
                System.out.println("恭喜你猜对了");
                break;
            }
        }
    }
}
