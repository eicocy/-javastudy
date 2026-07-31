package com.longen.ooptest9;

public class Student {
    private String name;
    private int age;
    private String gender;
    private int height;

    public Student(){
        System.out.println("空参构造方法被调用");
    }
    public Student(String name, int age,String gender,int height){
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.height = height;
        System.out.println("有参构造方法被调用");
    }
    public void setName(String name){
        this.name = name;    }
    public String getName(){
        return name;
    }

    public void setAge(int age){
        this.age = age;
    }
    public int getAge(){
        return age;
    }
    public void setGender(String gender){
        this.gender = gender;
    }
    public String getGender(){
        return gender;
    }
    public void setHeight(int height){
        this.height = height;
    }
    public int getHeight(){
        return height;
    }



}
