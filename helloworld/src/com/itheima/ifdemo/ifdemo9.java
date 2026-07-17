package com.itheima.ifdemo;

import java.util.Scanner;

public class ifdemo9 {
    static void main(String[] args) {
        //电费梯度计算
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入电费使用量：");
        double useage = sc.nextDouble();
        double cost = 0;


        if (useage >= 0 && useage <= 100) {
            cost = useage * 0.5;
            System.out.println("电费为：" + cost);
        }
        else if (useage > 100 && useage <= 200) {
            cost = 100 * 0.5 + (useage - 100) * 0.8;
            System.out.println("电费为：" + cost);
        }
        else if (useage > 200) {
            cost = 100 * 0.5 + 100 * 0.8 + (useage - 200) * 1.2;
            System.out.println("电费为：" + cost);
        }else {
            System.out.println("电量必须是大于0的数，请重新输入");
        }


    }

}
