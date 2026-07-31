package com.itheima.suanfa;

import java.util.Random;
import java.util.Scanner;

public class test6 {
    public static void main(String[] args) {
        //彩票规则。
        //前区：1～35 选5个号码（唯一）
        //后区：1~12选2个号码（唯一）
        //跨区可重复
        //中奖规则。
        //一等奖：5+2
        //二等奖：5+1
        //三等奖：5+0 / 4+2
        //四等奖：4+1 / 3+2
        //五等奖：4+0 / 3+1 / 2+2
        //六等奖：3+0 / 1+2 / 2+1 / 0+2

        //利用random随机生成彩票号码
        int[] lotterynumber = createlotterynumber();
        System.out.print("开奖号码：");
        printlotterynumber(lotterynumber);

        //利用scanner模拟购买彩票
        int[] mylotterynumber = buylotterynumber();
        System.out.print("你的号码：");
        printlotterynumber(mylotterynumber);

        //判断中奖
        getWinnernumber(lotterynumber, mylotterynumber);
    }

    //判断中奖等级
    //arr1: 开奖号码, arr2: 用户购买的号码
    public static void getWinnernumber(int[] arr1, int[] arr2) {
        //统计前区命中个数
        int frontCount = 0;
        for (int i = 0; i < 5; i++) {
            if (contains(arr2[i], arr1, 0, 4)) {
                frontCount++;
            }
        }

        //统计后区命中个数
        int backCount = 0;
        for (int i = 5; i < 7; i++) {
            if (contains(arr2[i], arr1, 5, 6)) {
                backCount++;
            }
        }

        System.out.println("前区命中：" + frontCount + "个，后区命中：" + backCount + "个");

        //根据中奖规则判断奖项
        if (frontCount == 5 && backCount == 2) {
            System.out.println("恭喜，中了一等奖！");
        } else if (frontCount == 5 && backCount == 1) {
            System.out.println("恭喜，中了二等奖！");
        } else if ((frontCount == 5 && backCount == 0) || (frontCount == 4 && backCount == 2)) {
            System.out.println("恭喜，中了三等奖！");
        } else if ((frontCount == 4 && backCount == 1) || (frontCount == 3 && backCount == 2)) {
            System.out.println("恭喜，中了四等奖！");
        } else if ((frontCount == 4 && backCount == 0) || (frontCount == 3 && backCount == 1) || (frontCount == 2 && backCount == 2)) {
            System.out.println("恭喜，中了五等奖！");
        } else if ((frontCount == 3 && backCount == 0) || (frontCount == 2 && backCount == 1) || (frontCount == 1 && backCount == 2) || (frontCount == 0 && backCount == 2)) {
            System.out.println("恭喜，中了六等奖！");
        } else {
            System.out.println("很遗憾，未中奖！");
        }
    }

    public static int[] buylotterynumber() {
        int[] arr = new int[7];
        Scanner sc = new Scanner(System.in);

        //前区：1-35选5个号码
        for (int i = 0; i < 5;) {
            System.out.println("请输入第" + (i + 1) + "个前区号码（1-35）：");
            int number = sc.nextInt();
            if (number < 1 || number > 35) {
                System.out.println("输入的号码不在范围内，请重新输入");
                continue;
            }
            boolean flag = contains(number, arr, 0, i);
            if (flag) {
                System.out.println("当前号码已存在，请重新输入");
                continue;
            }
            arr[i] = number;
            i++;
        }

        //后区：1-12选2个号码
        for (int i = 0; i < 2;) {
            System.out.println("请输入第" + (i + 1) + "个后区号码（1-12）：");
            int number = sc.nextInt();
            if (number < 1 || number > 12) {
                System.out.println("输入的号码不在范围内，请重新输入");
                continue;
            }
            boolean flag = contains(number, arr, 5, 5 + i);
            if (flag) {
                System.out.println("当前号码已存在，请重新输入");
                continue;
            }
            arr[i + 5] = number;
            i++;
        }
        return arr;
    }

    public static int[] createlotterynumber() {
        int[] arr = new int[7];
        Random r = new Random();

        //生成前区5个唯一号码（1-35）
        for (int i = 0; i < 5;) {
            int number = r.nextInt(1, 36);
            boolean flag = contains(number, arr, 0, i);
            if (!flag) {
                arr[i] = number;
                i++;
            }
        }

        //生成后区2个唯一号码（1-12）
        for (int i = 0; i < 2;) {
            int number = r.nextInt(1, 13);
            boolean flag = contains(number, arr, 5, 5 + i);
            if (!flag) {
                arr[i + 5] = number;
                i++;
            }
        }
        return arr;
    }

    /**
     * 判断指定号码在数组的指定范围内是否已存在
     *
     * @param number 需要查找的目标号码
     * @param arr    待查找的数组
     * @param start  查找的起始索引（包含）
     * @param end    查找的结束索引（包含）
     * @return 如果数组指定范围内存在该号码返回true，否则返回false
     */
    public static boolean contains(int number, int[] arr, int start, int end) {
        for (int i = start; i <= end; i++) {
            if (arr[i] == number) {
                return true;
            }
        }
        return false;
    }

    public static void printlotterynumber(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            if (i == arr.length - 1) {
                System.out.print(arr[i]);
            } else {
                System.out.print(arr[i] + ", ");
            }
        }
        System.out.println("]");
    }
}



