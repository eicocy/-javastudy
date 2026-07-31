package com.itheima.array;

import javax.xml.transform.Source;
import java.sql.SQLOutput;

public class test6 {
    static void main(String[] args) {
        int[] arr = {1,1,2,2,2,2,3,3,3,4};
        int slow = 0;
        int quick = 1;
        while(quick < arr.length){
            //判断两个指针指向的数据是否相同
            if(arr[slow] != arr[quick]){
                slow++;
                arr[slow] = arr[quick];

            }
            quick++;
        }
        for (int i = 0; i <= slow; i++) {
            System.out.println(arr[i] + " ");
        }
    }
}
