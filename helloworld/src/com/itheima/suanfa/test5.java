package com.itheima.suanfa;

import javax.xml.transform.Source;

public class test5 {

        public static void main(String[] args) {
            //给定n个非负整数表示每个宽度为1的柱子的高度图，计算按此排列的柱子，下雨之后
            //能接多少雨水
            //输入：height =[0,1,0,2,1,0,1,3,2,1,2,1]
            //输出：6
            //解释：下面是由数组[0,1,0,2,1,0,1,3,2,1,2,1]表示的高度图，在这种情况下，可以接6
            //个单位的雨水（蓝色部分表示雨水
            int []  arr =  {0,1,0,2,1,0,1,3,2,1,2,1};
            //从左遍历，记录雨水 + 柱子总面积
            int []  leftmax = new int[arr.length];

            //定义第三方变量temp，记录最高的柱子；
            int temp = 0;
            //遍历数组，得到最终的
            for (int i = 0; i < arr.length; i++) {

                //判断
                if (temp > arr[i]) {
                    leftmax[i] = temp;
                }else {
                    leftmax[i] = arr[i];
                    temp = arr[i];
                }



            }
            int [] rightmax = new int[arr.length];
            temp = arr[arr.length - 1];

            for (int i = arr.length - 1; i >= 0; i--) {

                if (temp > arr[i]) {
                    rightmax[i] = temp;
                }else {
                    rightmax[i] = arr[i];
                    temp = arr[i];
                }
            }


            //聚交集
            int [] result = new int[arr.length];
            for (int i = 0; i < rightmax.length; i++) {
                //
                if(leftmax[i] < rightmax[i]){
                    result[i] = leftmax[i];

                }else {
                    result[i] = rightmax[i];
                }
            }

            //求和
            int sum = 0;
            for (int i = 0; i < result.length; i++)
            {
                sum = sum + result[i];
            }
            for (int i = 0; i < arr.length; i++) {
                sum = sum - arr[i];

            }
            System.out.println(sum);
        }

}
