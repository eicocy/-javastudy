package com.itheima.fangfa;

import java.lang.reflect.Array;

public class test1 {
    public static void main(String[] args) {

        int result = getsum(10, 20);
        System.out.println(result);
    }

    public static int getsum (int a, int b){
            int sum = a + b;
            return sum;
    }
}
