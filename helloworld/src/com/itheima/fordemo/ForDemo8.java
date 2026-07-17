package com.itheima.fordemo;

import java.util.Scanner;

public class ForDemo8 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个数字：");
        int n = sc.nextInt();


        int sum = 0;

        for(int i = 1; i <= n; i++){
            if (i % 2 == 0){
            sum = sum - i;

            }else {
            sum = sum + i;
            }

        }
        System.out.println(sum);


    }

}
