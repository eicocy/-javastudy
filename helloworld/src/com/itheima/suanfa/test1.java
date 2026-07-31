package com.itheima.suanfa;

import java.util.Scanner;

public class test1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("请输入数组的长度：");
        int length = scanner.nextInt();

        int[] nums = new int[length];

        System.out.println("请输入数组的元素：");
        for (int i = 0; i < length; i++) {
            nums[i] = scanner.nextInt();
        }

        System.out.println("请输入要删除的数字：");
        int val = scanner.nextInt();

        int slow = 0;
        int fast = 0;

        while (fast < length) {
            if (nums[fast] != val) {
                nums[slow] = nums[fast];
                slow++;
            }
            fast++;
        }

        System.out.println("删除后的数组长度：" + slow);
        System.out.println("删除后的数组元素：");
        for (int i = 0; i < slow; i++) {
            System.out.println(nums[i]);
        }
    }
}
