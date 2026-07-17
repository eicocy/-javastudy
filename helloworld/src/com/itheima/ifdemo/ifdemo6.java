package com.itheima.ifdemo;

import java.util.Scanner;

public class ifdemo6 {
    static void main(String[] args) {

        //请输入成绩
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入成绩：");
        int score = sc.nextInt();
        if (score <= 59 && score >= 0) {
            System.out.println("不合格");
        } else if (score >= 60 && score <= 70) {
            System.out.println("及格");
        } else if (score >= 71 && score <= 89) {
            System.out.println("良好");
        } else if (score >= 90 && score <= 100) {
            System.out.println("完美");
        } else {
            System.out.println("输入错误");
        }






    }
}
