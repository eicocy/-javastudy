package com.itlong.apidemo;

import java.util.Random;

public class Test {
    public static void main(String[] args) {
        //需求，查询API帮助文档，使用Random类中获取随机小数的方法
        //1.创建random的对象
        Random random = new Random();

        //2.调用方法活得一个随机的小数
        double num1 = random.nextDouble();
        System.out.println(num1);

        double num2 = random.nextDouble(0.0, 9999.0);
        System.out.println(num2);
        for (int i = 0; i < 100; i++) {
            double num3 = random.nextDouble(1.5, 2.7);
            System.out.println(num3);
        }



    }


}
