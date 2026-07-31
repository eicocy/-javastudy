package com.itlong.oopextendstest6;

public class ZTeacher extends Teacher{
    public ZTeacher() {
    }

    public ZTeacher(String name, int age, String subject) {
        super(name, age, subject);
    }

    @Override
    public void teach() {
        System.out.println("专业课老师正在教专业课知识");
    }
}
