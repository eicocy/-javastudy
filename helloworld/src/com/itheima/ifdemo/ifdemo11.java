package com.itheima.ifdemo;

import java.util.Scanner;

public class ifdemo11 {
    public static void main(String[] args) {
        //直角坐标系判断
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入x的值：");
        int x = sc.nextInt();
        System.out.println("请输入y的值：");
        int y = sc.nextInt();
        if (x > 0 && y > 0) {
            System.out.println("第一象限");
        } else if (x < 0 && y > 0) {
            System.out.println("第二象限");
        } else if (x < 0 && y < 0) {
            System.out.println("第三象限");
        } else if (x > 0 && y < 0) {
            System.out.println("第四象限");
        } else if (x == 0 && y != 0) {
            System.out.println("y轴");
        } else if (x != 0 && y == 0) {
            System.out.println("x轴");
        } else {
            System.out.println("原点");
        }
    }
}
