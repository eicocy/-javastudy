package com.itheima.array;

import java.util.Scanner;

public class test1 {

    public static void main(String[] args) {
        int[] arr = {33, 5, 22, 44, 55, 33};
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入一个要查找的数据:");
        int num = scanner.nextInt();
        boolean flag = false;


            for (int i = 0; i < arr.length; i++) {
                if (arr[i] == num) {
                    System.out.println("找到了要查找的数据,索引是:" + i);
                    flag = true;
                    break;
                }

            }if (!flag) {
            System.out.println("没有找到要查找的数据");
        }
    }
}

