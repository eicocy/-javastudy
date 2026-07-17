package com.itheima.fordemo;

import java.util.Scanner;

public class ForDemo5 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入数字a：");
        int a = sc.nextInt();
        System.out.println("请输入数字b：");
        int b = sc.nextInt();
        int sum = 0;

        for(int i = a; i <= b; i++){
            if (i % 3 == 0 && i % 5 == 0){
                sum = sum +1;

            }

        }
        System.out.println("能被3或5整除的数字有：" + sum +"个");

    }

}
