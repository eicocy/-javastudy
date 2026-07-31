package com.itlong.oopextendstest3;

public class ThirdGenerationPhone extends SecondGenerationPhone {


    @Override
    public void call() {
        System.out.println("开启视频");
        System.out.println("在打电话");
    }


    public void playphone(){
        System.out.println("用手机玩游戏");
    }
}
