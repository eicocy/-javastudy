package com.itheima.test;

public class moneycomputing {
    static void main(String[] args) {
        /*微信余额：0元
        支付宝余额：18元
        银行卡余额：20元
        问题一：请问现在一共有多少钱？
        问题二：微信收了18元红包，又发了2元红包，余额多少？*/

        double wechat = 0;
        double alipay = 18;
        double bankcard = 20;
        double total = wechat + alipay + bankcard;
        System.out.println("现在一共有多少钱？" + total + "元");
        double wechat2 = wechat + 18 - 2;
        System.out.println("微信收了18元红包，又发了2元红包，余额多少？" + wechat2);
    }
}
