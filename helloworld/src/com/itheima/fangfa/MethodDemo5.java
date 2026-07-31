package com.itheima.fangfa;

public class MethodDemo5 {
    public void main(String[] args) {


        double len = 5.5;
        double width = 4.5;
        double len2 = 8;
        double width2 = 4.5;
        double area2 = getArea(len2, width2);
        double area  = getArea(len, width);
        if (area > area2) {
            System.out.println("area 更大");
        } else if (area < area2) {
            System.out.println("area2 更大");
        }else {
            System.out.println("面积相等");
        }
    }

    public static double getArea(double len,double width) {
        return len * width;
    }

}
