package com.itheima.fangfa;

import java.util.Random;

public class MethodDemo2 {
    public void main(String[] args) {
        int[] arr = new int[10];
        Random r = new Random();
        for (int i = 0; i < arr.length; ){
            int num = r.nextInt(100) + 1;
            int count = 0;
            for (int j = 0; j < arr.length; j++){
                if (num == arr[j]){
                    count++;
                    break;
                }
            }
            boolean flag = isPrime(num, arr);

            if (!flag){
                arr[i] = num;
                i++;
            }
        }for (int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");}

    }
    public static boolean isPrime(int num,int [] arr) {
        for (int i = 0; i < arr.length; i++) {
            if (num == arr[i]) {
                return true;
            }
        }
        return false;
    }

}
