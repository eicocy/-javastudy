package com.itheima.fangfa;

import java.util.Scanner;

public class test3 {

    /*
    // 原来的代码：
    public static void main(String[] args) {
        // 利用键盘录入5个整数存入数组当中，如果分数超出范围需要重新录入
        Scanner scanner = new Scanner(System.in);
        int[] arr = new int[5];
        for (int i = 0; i < arr.length; i++) {
            System.out.println("请输入第" + (i + 1) + "位数");
            int num = scanner.nextInt();
            if (num < 0 || num > 100) {
                System.out.println("输入的分数超出范围，请重新输入");
                i--;
            } else {
                arr[i] = num;
            }
        }
        exnum(arr);
        int total = 0;
        for (int i = 0; i < arr.length; i++) {
            total += arr[i];
        }
        System.out.println("总分是：" + total);
        // 平均分是总分-最大值-最小值除以数组长度
        System.out.println("平均分是：" + (total - max - min) / (arr.length - 2));

    }

    public static void exnum(int[] arr) {
        int max = 0;
        int min = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        System.out.println("最大值是：" + max);
        System.out.println("最小值是：" + min);
        return;
    }
    */

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] arr = new int[5];

        for (int i = 0; i < arr.length; i++) {
            System.out.println("请输入第" + (i + 1) + "个评委的分数：");
            int score = scanner.nextInt();

            if (score < 0 || score > 100) {
                System.out.println("分数超出范围，请重新输入");
                i--;
            } else {
                arr[i] = score;
            }
        }

        int max = getMax(arr);
        int min = getMin(arr);
        int sum = getSum(arr);

        double avg = (sum - max - min) * 1.0 / (arr.length - 2);

        System.out.println("最高分是：" + max);
        System.out.println("最低分是：" + min);
        System.out.println("总分是：" + sum);
        System.out.println("最终平均分是：" + avg);
    }

    public static int getMax(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }

    public static int getMin(int[] arr) {
        int min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        return min;
    }

    public static int getSum(int[] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        return sum;
    }
}
