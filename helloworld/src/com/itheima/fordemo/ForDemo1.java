package com.itheima.fordemo;

public class ForDemo1 {
    // 程序入口方法，运行当前类时会从这里开始执行。
    static void main() {
        // for 循环结构：
        // 1. int i = 1：循环开始前，只执行一次，把 i 初始化为 1。
        // 2. i <= 5：每轮循环开始前判断条件，条件为 true 才会执行循环体。
        // 3. System.out.println(i)：循环体，打印当前 i 的值。
        // 4. i++：每轮循环体执行完后，让 i 增加 1。
        for(int i = 1;i <= 5; i++){
            System.out.println(i);
        }

    }



}
