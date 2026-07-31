package com.itlong.Stringdemo2;

import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
    /*
    boolean equals(要比较的字符串)            完全一样结果才是True 否则为False
    boolean equalsIgnoreCase(要比较的字符串)  忽略大小写
    练习：
    已知正确的用户名和密码，请用程序实现模拟用户登陆
    总共给三次机会，登陆之后，给出相应的提示







     */
        //字符串比较的两个方法
        //第一个方法。equals方法完全一致

//        String username = "zhangsan";
//        String rightusername = "Zhangsan";
//        boolean result = username.equals(rightusername);
//        System.out.println(result);
//
//        boolean result2 = username.equalsIgnoreCase(rightusername);
//        System.out.println(result2);
        //1.已知正确的用户名和密码
        String rightUsername = "zhangsan";
        String rightPassword = "123456";
        //2.让用户键盘录入登陆的用户密码；

        //3.比较用户输入的用户名和密码是否和正确的用户名和密码一致
//        if (username.equals(rightUsername) && password.equals(rightPassword)) {
//            System.out.println("登陆成功！");
//        } else {
//            System.out.println("登陆失败！");
//        }
        for (int i = 1; i < 3; i++) {
            Scanner sc = new Scanner(System.in);
            System.out.println("请输入用户名：");
            String username = sc.next();
            System.out.println("请输入密码：");
            String password = sc.next();
            boolean result = username.equals(rightUsername) && password.equals(rightPassword);
            if (result==true){
                System.out.println("登陆成功！");
                //跳出循环
                break;
            }else {
                //如果登陆失败，给出相应的提示
                //登陆失败，还剩下两次机会
                //登陆失败，还剩下一次机会
                if (i <= 2){
                    System.out.println("登陆失败，还剩下" + (3 - i) + "次机会");
                    continue;
                }else {
                    System.out.println("登陆失败，账号已经被锁定，请联系管理员！");
                }
            }
        }

    }
}
