package com.itlong.Stringdemo7;

import java.util.Scanner;

public class Test6Case2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入任意字符串：");
        String str = scanner.next();


        //直接在str后面补0
        int lastLineCount = str.length() % 8;
        int count = 8 - lastLineCount;
        if(count != 0){
            String line = "00000000".substring(0,count);
            str = str + line;
        }

        for (int i = 0; i < str.length(); i += 8) {
            String res = str.substring(i, i + 8);
            System.out.println(res);
        }

    }
}