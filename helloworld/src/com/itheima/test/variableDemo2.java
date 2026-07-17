package com.itheima.test;

public class variableDemo2 {
    static void main(String[] args) {
        /*
我方：叉子
对方：长手
攻击：220
攻击：210
防御：85
防御：80
血量：1012.5
血量：1223.3
技能加成：
1.2
技能加成：1.3
技能造成伤害的公式：攻击力*技能加成-对方防御力
普攻造成伤害的公式：攻击力-对方防御力
计算：
我方第一次进行普通攻击，造成多少伤害，对方还剩余多少血量？
我方第二次进行技能攻击，造成多少伤害，对方还剩余多少血量？ */

        // 记录我方攻击力
        int attack = 220;
        // 记录我方防御力
        int defense = 85;
        // 记录我方血量
        double blood = 1012.5;
        //记录我方技能加成
        double skillAdd = 1.2;
        //记录对方攻击力
        int enemyAttack = 210;
        // 记录对方防御力
        int enemyDefense = 80;
        // 记录对方血量
        double enemyBlood = 1223.3;
        // 记录技能加成
        double skillAdd2 = 1.3;
        //记录我方第一次造成的伤害
        int damage = attack - enemyDefense;
        //记录对象被第一次攻击后剩余的血量；
        double blood2 = enemyBlood - damage;
        //记录我方第一次攻击伤害 还剩多少血量
        System.out.println("我方第一次攻击造成" + damage + "点伤害" + "对方还剩余" + blood2 + "点血量");

        //我方第二次进行技能攻击，造成多少伤害，剩余多少血量
        int damage2 = (int)(attack * skillAdd2 - enemyDefense);
        //记录对象被第二次攻击后剩余的血量；
        double blood3 = enemyBlood - damage2;
        //记录我方第二次攻击伤害 还剩多少血量
        System.out.println("我方第二次攻击造成" + damage2 + "点伤害" + "对方还剩余" + blood3 + "点血量");
    }
}
