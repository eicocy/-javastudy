package com.itlong.Stringdemo7;

import java.util.Scanner;

public class Test5 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入一个字符串：");
        String str = scanner.next();

        if(str.equals("拜拜")){
            System.out.println("程序结束");
        }else {
            StringBuilder sb = new StringBuilder(str);
            System.out.println(sb.reverse().toString());
        }

    }
}
