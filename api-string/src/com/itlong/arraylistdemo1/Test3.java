package com.itlong.arraylistdemo1;

import java.util.ArrayList;

public class Test3 {
    public static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<>();
        Student s1 = new Student("001", "张三", 18);
        Student s2 = new Student("002", "李四", 19);
        Student s3 = new Student("003", "王五", 20);

        list.add(s1);
        list.add(s2);
        list.add(s3);

        for (int i = 0; i < list.size(); i++) {
            Student s = list.get(i);
            System.out.println(s.getId() + " " + s.getName() + " " + s.getAge());
        }

        int index = findStudent("005", list);
        System.out.println(index);
    }



    public static int findStudent(String id,ArrayList<Student> list){
            for (int i = 0; i < list.size(); i++){
                Student stu = list.get(i);
                if(stu.getId().equals(id)){
                    return i;
                }


            }return -1;
    }

}
