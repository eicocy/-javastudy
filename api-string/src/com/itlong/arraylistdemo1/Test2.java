package com.itlong.arraylistdemo1;

import java.util.ArrayList;

public class Test2 {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        Integer i1 = 10;
        Integer i2 = 20;
        Integer i3 = 30;


        list.add(i1);
        list.add(i2);
        list.add(i3);
        System.out.print("[");
        for (int i = 0; i < list.size(); i++) {
            Integer s = list.get(i);
            if (i == list.size() - 1){

                System.out.print(s + "]");
            }else{

                System.out.print(s + ", ");
            }
        }
    }
}
