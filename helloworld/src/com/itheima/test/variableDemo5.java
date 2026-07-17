package com.itheima.test;

import org.w3c.dom.ranges.Range;

public class variableDemo5 {
    /*BMI身体质量指数计算公式：BMI=体重+身高（体重单位：千克，身高单位：）
BMI 数值(kg/m)身
身体状态
健康风险
<18.5
消瘦
部分增加
18.5-23.9
正常
正常
24.0－26.9
偏胖
增加
27.0-29.9
肥胖
中度增加
≥30
严重肥胖
严重增加*/

    public static void main(String[] args) {

        double weight = 70;
        double height = 1.75;
        double bmi = weight / (height * height);
        System.out.println("BMI: " + bmi);

        //计算出你当前的身高，在标准BMI下，最多是多少千克？
        double maxWeight = height * height * 23.9;
        System.out.println("Max weight: " + maxWeight);
    }

}
