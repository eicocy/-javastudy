package com.longen.toolclasstest;

public class ArrayUitl {

    private ArrayUitl() {}

    public static String printArr(int[]arr){
        String result = "[";
        for (int i = 0; i < arr.length; i++) {
            if (i == arr.length - 1) {
                result =result + arr[i] + "]";
            } else {
                result =result + arr[i] + ", ";


            }
        }
        return result;
    }


    public static double getAverage(int[]arr){
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        } double avg = sum * 1.0 / arr.length;
        return avg;




    }

}
