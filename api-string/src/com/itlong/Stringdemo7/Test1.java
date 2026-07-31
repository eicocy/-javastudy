package com.itlong.Stringdemo7;

public class Test1 {
    public static void main(String[] args) {
        long start = System.currentTimeMillis();
        String  s = "";
        for (int i = 0; i < 1000000; i++) {
            s += "abc";
        }

        System.out.println(s);

        long end = System.currentTimeMillis();
        System.out.println("耗时：" + (end - start) + "ms");
    }


}
