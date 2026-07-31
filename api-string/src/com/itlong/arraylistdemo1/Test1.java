package com.itlong.arraylistdemo1;

import java.util.ArrayList;

public class Test1 {
    public static void main(String[] args) {
    //创建一个ArrayList集合的对象
        ArrayList<String> list = new ArrayList<>();



        boolean res = list.add("aaa");
        list.add("bbb");
        list.add("ccc");

        System.out.println(list);



        list.set(0, "zzz");
        System.out.println(list);


    }
}
