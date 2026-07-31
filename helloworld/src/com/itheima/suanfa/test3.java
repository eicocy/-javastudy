package com.itheima.suanfa;

// 定义公共类 test3，用于实现"求两个有序数组合并后的中位数"算法
public class test3 {

    // 主方法，程序的入口
    public static void main(String[] args) {
        // 定义第一个升序有序数组
        int [] arr1 = {1,3,5,7,9};
        // 定义第二个升序有序数组
        int [] arr2 = {2,4};

        // 调用求中位数方法，将两个有序数组传入，返回值赋给 number
        double number = findmediansortedtarrays(arr1, arr2);
        // 输出最终的中位数结果
        System.out.println(number);

    }

    // 方法：合并两个有序数组，并返回合并后数组的中位数
    // 参数 arr1：第一个有序数组
    // 参数 arr2：第二个有序数组
    // 返回值：合并后数组的中位数（double 类型）
    public static double findmediansortedtarrays(int[]arr1, int[] arr2){
        // 定义指针 a，指向 arr1 当前待比较元素的下标，初始为 0
        int a = 0;
        // 定义指针 b，指向 arr2 当前待比较元素的下标，初始为 0
        int b = 0;
        
        // 创建合并后的新数组 arr，长度为两个原数组长度之和
        int [] arr = new int[arr1.length + arr2.length];
        // 遍历新数组的每个位置，按从小到大的顺序填入元素
        for (int i = 0; i < arr.length; i++) {
            // 当两个数组都还有剩余元素时，比较并取较小值
            if (b< arr2.length && a< arr1.length){
                // 如果 arr1 当前元素更小，将其放入新数组
                if(arr1[a] < arr2[b]){
                    arr[i] = arr1[a];
                    // arr1 的指针后移一位
                    a++;
                }else{
                    // 否则将 arr2 当前元素放入新数组
                    arr[i] = arr2[b];
                    // arr2 的指针后移一位
                    b++;
                }
            }else {
                // 当其中一个数组已遍历完，将另一个数组的剩余元素依次放入新数组
                arr[i] = arr1[a];
                // arr1 的指针后移一位
                a++;
            }
        }
        // 遍历打印合并后的数组，元素之间用空格分隔，用于调试查看
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        // 判断合并后数组长度是否为偶数
        if (arr.length % 2 == 0){
            // 偶数个元素：中位数 = 中间两个元素之和除以 2.0（保证结果为小数）
            return (arr[arr.length / 2] + arr[arr.length / 2 - 1]) / 2.0;
        }else {
            // 奇数个元素：中位数 = 正中间的元素
            return arr[arr.length / 2];
        }
    }

}
