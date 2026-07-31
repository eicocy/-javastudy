package com.itlong.test2;

import java.util.Random;

public class test1 {
    //把任意手机号中间四位变成****
    public test1() {
    }

    public static String changePhone(String phone) {
        return phone.substring(0, 3) + "****" + phone.substring(7);
    }

    //保留邮箱名第一个字幕，保留@后面的内容
    public static String changeEmail(String email){
        int index = email.indexOf("@");
        return email.substring(0,1) + "****" + email.substring(index);
    }

    //随机产生一个18位的身份证
    public static String changeID() {
        Random random = new Random();
        String id = "";
        for (int i = 0; i < 18; i++) {
            id += random.nextInt(10);
        }
        return id;
    }

}
