package com.itlong.Stringdemo4;

import java.text.StringCharacterIterator;

public class Test1 {
    public static void main(String[] args) {
        /*
                public String substring(int beginIndex, int endIndex);
                返回一个从beginIndex开始到endIndex结束的子字符串
                public String substring(int beginIndex);
                返回一个从beginIndex开始到字符串末尾的子字符串


         */

        //1.定义一个字符串
        String str = "abcdefgh";
        System.out.println(str.substring(1,5));

        System.out.println(str.substring(2));

        String username = "zhangsan";
        char FirstName1 = username.charAt(0);
        String encryption = FirstName1 + "***";
        System.out.println(encryption);

        String FirstName2 = username.substring(0,5);
        System.out.println(FirstName2);



    }
}
