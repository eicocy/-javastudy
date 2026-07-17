package com.itheima.ifdemo;

import java.util.Scanner;

public class ifdemo4 {
    static void main(String[] args) {
        /*4判断布尔类型的变量*/
        //定义一个小数表示考试成绩
        //判断学生的考试成绩，如果大于等于6e分输出通过，否则不通过。
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入考试成绩：");
        int score = sc.nextInt();

        if (score>=0 && score <=100){
            if (score>60){
                System.out.println("通过");
            }else{
                System.out.println("不通过");
            }
        }else {
            System.out.println("输入的成绩有误");
        }

    }
}
