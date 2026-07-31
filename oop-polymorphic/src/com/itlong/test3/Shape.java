package com.itlong.test3;

// 图形父类（抽象类），定义所有图形共有的行为
// Rectangle 和 Circle 都继承它，实现各自的计算方式
public abstract class Shape {
    // 计算周长（抽象方法，子类必须实现）
    public abstract double getPerimeter();

    // 计算面积（抽象方法，子类必须实现）
    public abstract double getArea();
}
