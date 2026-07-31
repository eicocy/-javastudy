package com.longen.toolclasstest;

public class Test {

    public static void main(String[] args) {
        int []arr = {10,20,30,40,50};
        String res = ArrayUitl.printArr(arr);
        System.out.println(res);


        int []arr2 = {2,3,7,9,10};
        double average = ArrayUitl.getAverage(arr2);
        System.out.println("Average is : " + average);
    }
}
