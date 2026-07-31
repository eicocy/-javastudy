package com.itlong.Stringdemo7;

public class Test2 {
    public static void main(String[] args) {
        /*
                StringBuilder的构造方法：
                        public StringBuilder()：创建一个空的可变字符串序列。空参构造
                        public StringBuilder(String str)         创建一个包含指定字符串的可变字符串序列。


                StringBuilder的常见成员方法：
                public StringBuilder append(任意类型)；  添加数据，并返回对象本身
                public String toString()；  将当前对象转换为字符串返回。
                public reverse()；  将当前对象反转，并返回对象本身。
                public int length()；  获取当前对象的长度。




         */

        //1.创建StringBuilder的对象（容器）
        StringBuilder sb = new StringBuilder();
        System.out.println("---" + sb + "@@@");
        int len = sb.length();
        System.out.println("len:" + len);

        //2.创建StringBuilder的带参构造
        StringBuilder sb2 = new StringBuilder("abc");
        sb2.append("aaa");
        sb2.append("bbb");
        sb2.append("ccc");
        System.out.println(sb2);
        sb2.reverse();
        System.out.println(sb2);
        int len2 = sb2.length();
        System.out.println("len2:" + len2);
        String res = sb2.toString();
        System.out.println("res:" + res);

    }
}
