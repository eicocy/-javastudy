package com.itheima.array;

import java.util.Scanner;

public class ArrayDemo2 {
    static void main(String[] args) {
        int[]arr = {10,20,30,40,50};
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入要查询的元素：");
        int num = scanner.nextInt();

        System.out.println("num = " + arr[num]);



    }
}
