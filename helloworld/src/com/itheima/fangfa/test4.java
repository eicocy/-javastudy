package com.itheima.fangfa;

import java.text.StringCharacterIterator;
import java.util.Scanner;

public class test4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int [] arr = new int[10];
        for (int i = 0; i < arr.length; i++) {
            System.out.println("请输入第" + (i + 1) + "个同学的数学成绩");
            arr[i] = scanner.nextInt();
            if (arr[i] < 0 || arr[i] > 100) {
                System.out.println("输入的成绩超出范围，请重新输入");
                i--;
            }
        }
        numpass(arr);
        percenpass(arr);
        average(arr);
        max(arr);
    }

    public static void numpass(int [] arr) {
        int pass = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] >= 60) {
                pass++;
            }
        }
        System.out.println("及格人数是：" + pass);
    }
    public static void percenpass(int []arr ){
        double pass = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] >= 60) {
                pass++;
            }
        }
        System.out.println("及格人数是：" + pass);
        System.out.println("及格百分比是：" + pass / arr.length * 100 + "%");
    }
    public static void average(int[]arr){
        int total = 0;
        for (int i = 0; i < arr.length; i++) {
            total += arr[i];
        }
        System.out.println("总分是：" + total);
        System.out.println("平均分是：" + total / arr.length);
    }

    public static void max(int [] arr){
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if(max < arr[i])
                max = arr[i];
        }
        System.out.println("最大值是：" + max);
    }
}
