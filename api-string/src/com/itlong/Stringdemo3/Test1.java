package com.itlong.Stringdemo3;

import java.util.Scanner;

public class Test1 {
    public static void main(String[] args) {
        /*
            public char charAt(int index):
            public int lenth();
            需求：键盘录入一个字符串，使用程序实现在控制台遍历该字符


         */
        //1.charAt
        String str = "你好你好123";
        char c = str.charAt(3);
        System.out.println(c);

        //2.length
        int length = str.length();
        System.out.println(length);

        //键盘录入一个字符串，使用程序实现遍历该字符串
        //1.键盘录入一个字符串
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个字符串：");
        String s = sc.next();

        for (int i = 0; i < s.length(); i++) {
            char cc = s.charAt(i);
            System.out.print(cc);

        }



    }


}
