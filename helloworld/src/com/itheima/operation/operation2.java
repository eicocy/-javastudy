package com.itheima.operation;

import java.util.Scanner;

public class operation2 {
    static void main(String[] args) {
        /*描述给定秒数seconds，将其转换为对应的小时数、分钟数和秒数，使得总时间不变，但分钟数和秒数都不超过59。

        输入描述：
        在一行中输入一个整数seconds，表示要转换的秒数，满足（0≤seconds≤10的八次方）。
        输出描述：
        一行，包含三个整数，依次为输入整数对应的小时数、分钟数和秒数（可能为零），中间用一个空格隔开。 */
        Scanner sc = new Scanner(System.in);
        //定义秒数
        int seconds = sc.nextInt();
        int hours = seconds / 3600; // 计算小时数
        System.out.println(hours); // 输出小时数
        int minutes = (seconds % 3600) / 60; // 计算分钟数
        System.out.println(minutes); // 输出分钟数
        int remainingSeconds = seconds % 60; // 计算剩余的秒数
        System.out.println(remainingSeconds); // 输出剩余的秒数



    }
}
