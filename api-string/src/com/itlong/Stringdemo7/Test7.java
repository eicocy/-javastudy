package com.itlong.Stringdemo7;

import java.util.Scanner;

public class Test7 {
    public static void main(String[] args) {
            /*
            定义一个字符串，打乱里面的内容
            "abcd"
            "badc"
             */
        // 1. 创建键盘录入对象，用于接收用户输入
        Scanner scanner = new Scanner(System.in);
        // 2. 提示用户输入字符串
        System.out.println("请输入一个字符串：");
        // 3. 获取用户输入的字符串
        String str = scanner.next();
        // 4. 将字符串转换为字符数组，方便对每个字符进行操作
        char[] chars = str.toCharArray();
        // 5. 遍历字符数组，通过随机交换字符位置来实现字符串打乱
        for (int i = 0; i < chars.length; i++) {
            // 5.1 生成一个 0 ~ chars.length-1 的随机索引
            int randomIndex = (int) (Math.random() * chars.length);
            // 5.2 将当前位置的字符与随机位置的字符进行交换
            char temp = chars[i];
            chars[i] = chars[randomIndex];
            chars[randomIndex] = temp;
        }
        // 6. 将打乱后的字符数组重新转成字符串
        String shuffledStr = new String(chars);
        // 7. 输出打乱后的字符串
        System.out.println(shuffledStr);

    }
    


}
