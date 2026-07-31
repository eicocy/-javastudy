package com.itlong.Stringdemo7;

import java.util.Scanner;

public class Test6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入任意字符串：");
        String str = scanner.next();
        //键盘输入任意字符串，请按长度8拆分每个字符串并进行输出
        //长度不是8倍整数的字符串，请在后面补数字0，空字符串不处理
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            System.out.print(c);
        if((i+1) % 8 == 0){
            System.out.println();
        }
        }
        int a = 8 - str.length() % 8;
        System.out.print("0".repeat(a));
    }
}

        






