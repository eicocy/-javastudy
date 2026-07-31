package com.itlong.Stringdemo6;

public class Test1 {
    public static void main(String[] args) {
        //是否包含 ，contains;
        String str = "abcdaefga";
        boolean b = str.contains("abc");
        System.out.println(b);

        boolean b2 = str.startsWith("abc");
        System.out.println(b2);


        boolean b3 = str.startsWith("abc",1);
        System.out.println(b3);

        int i = str.lastIndexOf(97);
        System.out.println(i);







    }
}
