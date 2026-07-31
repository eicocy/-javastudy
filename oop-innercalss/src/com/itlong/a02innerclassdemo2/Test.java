package com.itlong.a02innerclassdemo2;

public class Test{
    public static void main(String[] args) {
        //Student s = new Student();
        //调用匿名内部成员
        //goSwiming(s);
        /*
        匿名内部类定义格式
        new 类名/按口名（）{
        重写类/按口里面的方法}



         */
        Swim s = new Swim() {
            @Override
            public void swim() {
                System.out.println("学生正在游泳");
            }
        };
        goSwiming(s);
    }


    public static void goSwiming(Swim s) {
        s.swim();
    }






}
