package com.itheima.array;

import java.util.Scanner;

public class ArrayDemo4 {
    static void main(String[] args) {
        int[]arr = new int[5];
        Scanner scanner = new Scanner(System.in);
        for (int i = 0; i < arr.length; i++){
            System.out.println("请输入一个整数:");
            arr[i] = scanner.nextInt();
        }

        for (int i = 0; i < arr.length; i++){
            System.out.println(arr[i]);
        }






    }
}
