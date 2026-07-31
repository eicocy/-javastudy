package com.itlong.Stringdemo5;

import java.util.Scanner;

public class Test1 {
    public static void main(String[] args) {
        /*
            String replace(旧值，新值)替换
            注意：只有返回值才是替换之后的结果
            需求：过滤玩游戏中骂人的脏话

         */

        //定义字符串
//        String str = "我是一个爱玩的sb";
//        String res = str.replace("sb", "****");
//        System.out.println(res);
        String [] arr = {"TMD", "SB","NMD","LJ","sb"};

        Scanner sc = new Scanner(System.in);
        System.out.println("请输入要过滤的脏话：");
        String str = sc.next();
        for (int i = 0; i < arr.length; i++) {
            str = str.replace(arr[i], "***");
        }
        System.out.println(str);

    }


}
