package com.itlong.test2;

import java.util.Scanner;

import static com.itlong.test2.test1.changePhone;
import static com.itlong.test2.test1.changeEmail;
public class test {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入手机号：");
        String phone = scanner.next();

        System.out.println("请输入邮箱：");
        String email = scanner.next();

        System.out.println("修改后的手机号：" + changePhone(phone));
        System.out.println("修改后的邮箱：" + changeEmail(email));
    }

}
