package com.itlong.test1;

public class Test {

    public static void main(String[] args) {

        StudentManager sm = new StudentManager();
        Student stu = new Student("张三", "zhangsan", "123456");

        sm.register(stu);


        //创建一个老师的对象
        Teacher t = new Teacher("李四", "lisi", "654321");
        sm.register(t);
    }
}
