package com.itlong.test2;

import java.util.Random;

public class test3 {
    public static void main(String[] args) {

/*
1．生成一个初步的验证码：Wefg1
1.1生成四个随机的字母拼接
1.1.1把这些随机的内容都放入到数组当中长度52char类型的数组：a-zA-z
1.1.2生成一个随机的索引
1.1.3通过这个随机的索引，获取随机的元素
1.1.4重复4次（拼接）
 */
        char[] arr = new char[52];
        for (int i = 0; i < 26; i++) {
            arr[i] = (char)('a' + i);
        }
        for (int i = 0; i < 26; i++){
            arr[i + 26] = (char)('A' + i);
        }

        Random r =new Random();
        int index = r.nextInt(arr.length);

        String str = "";
        for (int i = 0; i < 4; i++) {
            int index1 = r.nextInt(arr.length);
            str += arr[index1];
        }
        System.out.println(str);

        str = str + r.nextInt(10);
        //将最后一位数字和一位随机字母互换
        //将字符串转换为字符数组，便于对单个字符进行操作
        char[] arr1 = str.toCharArray();
        //打印互换前的字符数组，用于验证效果
        System.out.println(arr1);

        //生成一个随机索引，范围是 0 到 arr1.length-2（即除最后一位外的随机位置）
        int index2 = r.nextInt(arr1.length - 1);
        //将随机索引位置的字符转换为字符串，临时保存该字符
        String temp = arr1[index2] + "";
        //将最后一位字符赋值到随机索引位置，完成该位置的替换
        arr1[index2] = arr1[arr1.length - 1];
        //将临时保存的原随机位置字符赋值到最后一位，完成互换
        arr1[arr1.length - 1] = temp.charAt(0);
        //打印互换后的字符数组，查看最终验证码结果
        System.out.println(arr1);

    }



}
