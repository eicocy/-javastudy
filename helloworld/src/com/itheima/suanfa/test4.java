package com.itheima.suanfa;

import java.util.Random;

public class test4 {

    public static void main(String[] args) {

        int a = 0;
        int b = 0;
        int c = 0;
        int d = 0;
        int e = 0;
        int x = 0;
        Random random = new Random();
        for (int i = 1; i <= 1000; i++) {
            //random范围是0-5
            int num = random.nextInt(6);

            switch (num) {
                case 0:
                    x++;
                    break;
                case 1:
                    a++;
                    break;
                case 2:
                    b++;
                    break;
                case 3:
                    c++;
                    break;
                case 4:
                    d++;
                    break;
                case 5:
                    e++;
                    break;
            }
        }
        System.out.println("A候选人的选票是：" + a +"票"+ "得票率为：" + a/1000.0);
        System.out.println("B候选人的选票是：" + b +"票"+ "得票率为：" + b/1000.0);
        System.out.println("C候选人的选票是：" + c +"票"+ "得票率为：" + c/1000.0);
        System.out.println("D候选人的选票是：" + d +"票"+ "得票率为：" + d/1000.0);
        System.out.println("E候选人的选票是：" + e +"票"+ "得票率为：" + e/1000.0);
        int []arr = {a,b,c,d,e};
        int max = arr[0];
        //找出得票最多的人。即找出数组中的最大值。
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        System.out.println("最高得票数为：" + max +"票");
        System.out.println("弃票数为：" + x +"票"+ "弃票率为：" + x/1000.0);

    }
}
