package com.itlong.oopextendstest5;

import javax.crypto.interfaces.PBEKey;

public class Student {
        String name = "同学";
        int age= 18;

        public Student(){
            System.out.println("无参构造方法被执行了");
            this("同学",18);
        }

        public Student(String name,int age){
            super();
            this.name = name;
            this.age = age;
        }


}
