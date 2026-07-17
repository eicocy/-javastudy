package com.itheima.operation;

import java.util.Scanner;

public class operation1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("请输入一个三位数："); // 提示用户输入一个三位数
        int number = sc.nextInt(); // 接收用户输入的整数，并保存到 number 变量中

        int ge = number % 10; // 用三位数除以 10 取余，得到个位数字
        int shi = number / 10 % 10; // 先去掉个位，再除以 10 取余，得到十位数字
        int bai = number / 100 % 10; // 先去掉十位和个位，再除以 10 取余，得到百位数字

        System.out.println("个位是：" + ge); // 打印个位数字
        System.out.println("十位是：" + shi); // 打印十位数字
        System.out.println("百位是：" + bai); // 打印百位数字
    }
}
