package com.itlong.Stringdemo7;

import java.util.Random;

public class Test7A {
    public static void main(String[] args) {
        // 1. 定义一个待打乱的原始字符串
        String str = "helbo";

        // 2. 创建随机数对象，用于生成随机索引
        Random random = new Random();
        // 3. 将字符串转换为字符数组，方便对每个字符进行操作
        char[] arr = str.toCharArray();
        // 4. 遍历字符数组，通过随机交换字符位置来打乱字符串
        for (int i = 0; i < arr.length; i++) {
            // 4.1 生成一个 0 ~ arr.length-1 的随机索引
            int index = random.nextInt(arr.length);
            // 4.2 将当前位置的字符与随机位置的字符进行交换
            char temp = arr[i];
            arr[i] = arr[index];
            arr[index] = temp;
        }

        // 5. 将打乱后的字符数组重新转成字符串
        String result = new String(arr);
        // 6. 输出打乱后的字符串
        System.out.println(result);
    }
}
