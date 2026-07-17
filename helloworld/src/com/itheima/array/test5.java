package com.itheima.array;

import java.util.Random;

public class test5 {
    static void main(String[] args) {
        Random r = new Random();
        //初始化数组
        int[] arr = new int[10];
        //生成随机数
        for (int i = 0; i < arr.length; i++) {
            int num = r.nextInt(100)+1;
            int count = 0;
                for (int j = 0; j < arr.length; j++) {
                    if (num == arr[j]){
                    count++;
                    break;
                }
                
            }if(count == 0){
                arr[i] = num;
        }
        }for (int i = 0; i < arr.length; i++)
            System.out.print(arr[i] + " ");
            System.out.println();



    }
}
