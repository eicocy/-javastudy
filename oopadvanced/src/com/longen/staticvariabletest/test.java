package com.longen.staticvariabletest;

public class test {
        public static void main(String[] args) {




            Student stu1 = new Student();
            stu1.name = "张三";
            stu1.age = 18;


            Student stu2 = new Student();
            stu2.name = "李四";
            stu2.age = 19;
            stu2.teacherName = "张老师";

            System.out.println(stu1.name + " " + stu1.age + " " + Student.teacherName);
            System.out.println(stu2.name + " " + stu2.age + " " + Student.teacherName);







        }

}
