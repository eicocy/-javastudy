
package com.itheima.ctrldemo;

import java.util.Scanner;


public class ctrldemo3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int answer = 66;

        while (true) {
            System.out.println("请输入你猜的数字：");
            int guess = sc.nextInt();
            if (guess > answer) {
                System.out.println("太大了");
            } else if (guess < answer) {
                System.out.println("太小了");
            } else {
                System.out.println("恭喜你猜对了");
                break;
            }
            // 在这里写判断
        }
    }
}