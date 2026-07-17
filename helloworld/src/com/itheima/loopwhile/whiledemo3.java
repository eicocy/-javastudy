package com.itheima.loopwhile;

public class whiledemo3 {

    //珠穆朗玛峰8848860mm 纸张0.1mm


    static void main(String[] args) {
        double paper = 0.1;
        int sum = 0;
        for(; paper <= 8848860; paper = paper *2){
            sum ++;
        }
        System.out.println("纸张层数为：" + sum  );


    }


}
