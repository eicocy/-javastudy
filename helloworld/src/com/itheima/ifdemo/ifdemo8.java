package com.itheima.ifdemo;

import java.util.Scanner;

public class ifdemo8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double weight = sc.nextDouble();
        double height = sc.nextDouble();
        double bmi = weight / (height * height);

        if (bmi < 18.5) {
            System.out.println("过轻,健康风险部分增加。BMI为：" + bmi);
        } else if (bmi >= 18.5 && bmi < 24.9) {
            System.out.println("正常,健康风险一般。BMI为：" + bmi);
        } else if (bmi >= 25 && bmi < 29.9) {
            System.out.println("过重,健康风险增加。BMI为：" + bmi);
        } else {
            System.out.println("肥胖,健康风险很高。BMI为：" + bmi);
        }




    }
}
