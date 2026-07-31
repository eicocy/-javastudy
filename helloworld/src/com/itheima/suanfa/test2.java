package com.itheima.suanfa;

import java.util.Random;

public class test2 {
    public  static void main(String[] args) {
        int M = 20000;//分
        int N = 5;//个

        //利用循环抽取红包

        Random r = new Random();
        if (M < N){
            System.out.println("红包金额不够，请充值~");
        }else {
            for (int i = 1; i <= N - 1; i++) {
                //利用random进行随机抽取
                int mymoney = r.nextInt(M - (5 - i)) + 1;
                M = M - mymoney;

                System.out.println("第" + i + "个抢到" + mymoney + "分");


            }
            System.out.println("第" + N + "个抢到" + M + "分");

        }

    }
}
