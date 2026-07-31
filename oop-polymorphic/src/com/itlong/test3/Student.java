package com.itlong.test3;

// 原有代码：Student 中用了两个独立方法分别接收 Rectangle 和 Circle，这不是多态
// public class Student {
//     String name;
//     int age;
//     public Student() {}
//     public Student(String name, int age) { this.name = name; this.age = age; }
//     public String getName() { return name; }
//     public void setName(String name) { this.name = name; }
//     public int getAge() { return age; }
//     public void setAge(int age) { this.age = age; }
//     public void getStudentInfo() { System.out.println("Name: " + name + ", Age: " + age); }
//     public void getRectangleArea(Rectangle rectangle) {
//         double area = rectangle.getLength() * rectangle.getWidth();
//         System.out.println("The area of the rectangle is: " + area);
//     }
//     public void getCircleArea(Circle circle) {
//         double area = circle.getPi() * circle.getRadius() * circle.getRadius();
//         System.out.println("The area of the circle is: " + area);
//     }
// }

// 正确做法：用一个方法接收 Shape 父类类型，利用多态统一处理
public class Student {
    String name;
    int age;

    public Student() {
    }

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void getStudentInfo() {
        System.out.println("Name: " + name + ", Age: " + age);
    }

    // 多态的核心：参数类型是父类 Shape，运行时根据实际对象调用对应子类的方法
    // 这样既能处理 Rectangle，也能处理 Circle，只需一个方法
    public void useShape(Shape shape) {
        System.out.println("图形周长: " + shape.getPerimeter());
        System.out.println("图形面积: " + shape.getArea());
    }
}



