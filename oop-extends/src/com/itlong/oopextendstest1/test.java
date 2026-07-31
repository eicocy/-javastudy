package com.itlong.oopextendstest1;

public class test {
        public static void main(String[] args) {
        Student s = new Student();
        s.name = "小时式";

        s.age = 19;
        s.grade = "一年级";

            System.out.println(s.name + " " + s.age + " " + s.grade);

        s.eat();
        s.study();

            System.out.println("---------------------------");

        Teacher t = new Teacher();
        t.name = "阿伟老师";
        t.age = 20;
        t.subject = "数学";
            System.out.println(t.name + " " + t.age + " " + t.subject);


        t.eat();
        t.teach();




        }


}
