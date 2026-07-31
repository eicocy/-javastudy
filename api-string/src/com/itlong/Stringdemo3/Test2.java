package com.itlong.Stringdemo3;

import java.util.Scanner;

public class Test2 {
    public static void main(String[] args) {
        /*
            键盘录入一个字符串，统计该字符串中大写字母字符，小写字母字符
            数字字符出现的次数（不考虑其他字符）
         */
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个字符串：");
        String str = sc.next();

        //2.遍历字符串，得到每一个字符
        int upperCaseCount = 0;
        int lowerCaseCount = 0;
        int digitCount = 0;
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (c >= 'A' && c <= 'Z') {
                //大写
                upperCaseCount++;
            } else if (c >= 'a' && c <= 'z') {
                //小写
                lowerCaseCount++;
            } else if (c >= '0' && c <= '9') {
                digitCount++;
            }else {
                System.out.println("当前字符不参与统计");
            }

        }
        System.out.println("大写字母出现的次数为：" + upperCaseCount);
        System.out.println("小写字母出现的次数为：" + lowerCaseCount);
        System.out.println("数字出现的次数为：" + digitCount);




    }
}
