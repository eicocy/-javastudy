package com.itlong.test3;

// 原有代码：只创建了 Student，没有创建图形对象，也没有调用图形相关方法
// public class Test {
//     public static void main(String[] args) {
//         Student student = new Student();
//         student.getStudentInfo();
//     }
// }

// 正确做法：创建图形对象，用父类 Shape 类型接收（多态），传给 Student 的 useShape 方法
public class Test {
    public static void main(String[] args) {
        Student student = new Student("张三", 20);
        student.getStudentInfo();

        // 父类引用指向子类对象 —— 这就是多态
        Shape rectangle = new Rectangle(5, 3);
        Shape circle = new Circle(4, 3.14);

        System.out.println("=== 长方形 ===");
        student.useShape(rectangle);  // 运行时调用 Rectangle 的 getPerimeter 和 getArea

        System.out.println("=== 圆形 ===");
        student.useShape(circle);     // 运行时调用 Circle 的 getPerimeter 和 getArea
    }
}
