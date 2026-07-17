package com.itheima.loopwhile;

public class whiledemo2 {
    static void main(String[] args) {
        double cash = 100000;

        int year = 0;
        while (cash < 200000){
            cash = cash + (cash * 0.017);
            year++;
        }

        System.out.println("需要" + year + "年");
        System.out.println("最终金额为" + cash);
    }
}
