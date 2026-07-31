package com.itlong.test1;

public class StudentManager {
    //定义一个方法表示注册

    public void register(Person person) {
        //姓名为张三的同学注册成功，账号zhangsan，密码123456
        System.out.println(person.getName() + "的账户注册成功，账号" + person.getUsername() + "，密码" + person.getPassword());
        person.work();
    }



}
