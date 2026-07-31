package com.itlong.Stringdemo3;

public class ArrayUtil {
    private ArrayUtil() {}

    public static String arrayToString(int[] arr) {
        String str = "[";
        for (int i = 0; i < arr.length; i++) {
            if (i == arr.length - 1) {
                str = str + arr[i] + "]";
            }else{
                str = str + arr[i] + ",";
            }


        }
        return str;
    }


}
