package com.itlong.test2;

import java.util.Scanner;

public class test2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入一个字符串：");
        String str = scanner.nextLine();
        String str1 = str.trim();

        StringBuilder sb = new StringBuilder(str1);
        //返回字符串中最后一个单词的长度

        System.out.println(sb.toString());
        int len = 0;
        for (int i = sb.length() - 1; i >= 0; i--) {
            if(sb.charAt(i) != ' '){
                len++;
            }else {
                break;
            }
        }

        System.out.println("字符串中最后一个单词的长度为：" + len);

    }

}
