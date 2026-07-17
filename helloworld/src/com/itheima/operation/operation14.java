package com.itheima.operation;

public class operation14 {
    static void main(String[] args) {
        //寻找7的有缘数，定义一个两位整数，只要该数字包含七或者是7的背书，就是7的有缘数
        int num = 22;
        int ge = num % 10;
        int shi = num / 10;

        //判断是否为7的有缘数
        boolean result = ge == 7 || shi == 7 || num % 7 == 0;
        System.out.println(result);



    }

}
