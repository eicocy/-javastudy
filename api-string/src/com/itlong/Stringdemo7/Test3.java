package com.itlong.Stringdemo7;

public class Test3 {
    public static String arrayToString2(int[] arr) {

        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < arr.length; i++) {
            if(i == arr.length - 1){
                sb.append(arr[i]).append("]");
            }else {
                sb.append(arr[i]).append(",");
            }
        }
        return sb.toString();
    }

    public static String arrayReverse(String[] arr){
        StringBuilder sb = new StringBuilder();
        for (int i = arr.length - 1; i >= 0; i--) {
            sb.append(arr[i]).append(",");
        }
        return sb.toString();
    }
}
