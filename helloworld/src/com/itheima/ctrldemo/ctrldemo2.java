package com.itheima.ctrldemo;

import java.util.Scanner;

public class ctrldemo2 {
    static void main(String[] args) {
        //初始生命值
        int hp = 100;

        //收到了x点伤害
        System.out.println("请输入受到的伤害：");
        //创建Scanner对象
        Scanner sc = new Scanner(System.in);
        //接收用户输入
        int damage = sc.nextInt();
        System.out.println("请输入恢复的血量：");
        int add = sc.nextInt();
        if (add >= 0 && damage >= 0) {

            //计算当前血量
            hp = hp - damage;
            //游戏人物不会死亡。最少一点血；
            if (hp <= 0) {
                hp = 1;
            }
            System.out.println("当前血量为：" + hp);
            hp = hp + add;
            if (hp>200){
                hp = 200;
            }
            System.out.println("当前血量为：" + hp);
        } else   {
            System.out.println("输入的数字有误");
        }
    }

}
