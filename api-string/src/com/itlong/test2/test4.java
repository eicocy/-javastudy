package com.itlong.test2;
import java.math.BigInteger;
import java.util.Scanner;
public class test4 {

//    键盘输入两个字符串表示的非负整数，求它们的乘积。
//    注意：需要考虑键盘录入的数据过大，超出int取值范围的情况。

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("请输入两个字符串表示的非负整数：");
        String num1 = sc.nextLine();
        String num2 = sc.nextLine();
        BigInteger b1 = new BigInteger(num1);
        BigInteger b2 = new BigInteger(num2);
        BigInteger result = b1.multiply(b2);
        System.out.println("乘积为：" + result);
    }
}
