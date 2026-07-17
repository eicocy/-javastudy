package com.itheima.test;
import java.util.Scanner;
public class variableDemo6 {

    static void main(String[] args) {
        // 找到scanner调用
        Scanner sc = new Scanner(System.in);
        // 提示用户输入数字
        int num = sc.nextInt();
        // 输出结果
        System.out.println("你输入的数字是：" + num);
        double num2 = sc.nextDouble();
        System.out.println("你输入的数字是：" + num2);

        double num3 = num + num2;
        System.out.println("他两之合是:" + num3);
    }
}
