package com.itlong.oopextendstest2;

public class Test {
        public static void main(String[] args) {
        Android a = new Android();
        a.Brand = "魅族";
        a.Price = 1289.9;
            System.out.println("品牌：" + a.Brand + " 价格：" + a.Price);
        a.call();
        a.Text();
        a.NFC();

        //IOS
        IOS i = new IOS();
        i.Brand = "苹果";
        i.Price = 5499.9;
            System.out.println("品牌：" + i.Brand + " 价格：" + i.Price);
        i.call();
        i.Text();

        Laptop L = new Laptop();
        L.Brand = "联想";
        L.Price = 4999.9;
            System.out.println("品牌：" + L.Brand + " 价格：" + L.Price);
        L.coding();



        }
}
