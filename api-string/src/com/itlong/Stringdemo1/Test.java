package com.itlong.Stringdemo1;

public class Test {
    public static void main(String[] args) {
        /*
                第一种：直接赋值
                第二种：new关键字
                       public string()
                       public string(String original)
                       public string(char[]chs)
                       public string(byte[]chs)

         */

        //1.直接赋值
        String s = "abc";
        System.out.println(s);
        //2.new+空参构造
        String s1 = new  String();
        System.out.println("--" + s1 + "@@");

        //3.new +有参构造
        String s2 = new String(s);
        System.out.println(s2);

        //4.new + 有参构造（字符数组）
        char[]chs = {'a','b','c','d','e'};
        String s3 = new String(chs);
        System.out.println(s3);

        //5.new + 有参构造（字节数组）
        byte[]bytes = {97,98,99,100,101};
        String s4 = new String(bytes);
        System.out.println(s4);
    }
}
