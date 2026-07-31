package com.itlong.oopextendstest6;

public class TTeacher extends Teacher{

    public TTeacher() {
    }

    public TTeacher(String name, int age, String subject) {
        super(name, age, subject);
    }


    @Override
    public void teach() {
        System.out.println("通识老师正在教通识只是");
    }
}
