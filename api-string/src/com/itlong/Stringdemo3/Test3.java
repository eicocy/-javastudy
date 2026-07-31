package com.itlong.Stringdemo3;

public class Test3 {
    public static void main(String[] args) {
        /*
        定义一个方法，把int数组中的数据按照指定的格式拼接成一个字符串返回
        调用该方法，并在控制台输出结果
        例如：
        数组为int []arr = {1,2,3}
        执行方法后输出结果为[1,2,3]

         */
        int[]arr = {1,2,3};
        String str = ArrayUtil.arrayToString(arr);
        System.out.println(str);

    }
}
