package com.eco.ui;

import com.eco.domain.HeroCharacter;
import com.eco.domain.EnemyCharacter;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class FightingGame {
    public void gameStart(String username){
        System.out.println("=======================");
        System.out.println("🎮🎮🎮🎮" + username + "欢迎进入游戏");
        System.out.println("=======================");

        HeroCharacter player = createPlayCharacter(username);
        System.out.println("角色创建成功!");
        System.out.println("☀ 初始属性为:" + player.show());
        System.out.println("☀ 拥有的技能：" + player.showSkill());
        ;
        ArrayList<EnemyCharacter> enemyList = new ArrayList<>();

        enemyList.add(new EnemyCharacter("初级战士", 80, 15, 10, "猛击"));
        enemyList.add(new EnemyCharacter("敏捷刺客", 60, 20, 5, "快速攻击"));
        enemyList.add(new EnemyCharacter("重装坦克", 120, 10, 20, "防御姿态"));
        enemyList.add(new EnemyCharacter("神秘法师", 70, 25, 8, "火球术"));

        //准备战斗
        int count = 1; //记录当前战斗的是第几个敌人
        int wins = 0;  //记录我当前的胜场

        //游戏当中，和多个敌人进行战斗，直到我的生命为0；
        while (player.isAlive()){
            //进入循环，我方开始战斗
            //重置敌人属性，敌人属性每场HP + 10，ATK + 3，DEF +2 （敌人：越来越难打）（第二场的时候开始增加）
            for (int i = 0; i < enemyList.size(); i++) {
                EnemyCharacter  c = enemyList.get(i);
                c.maxHP = c.maxHP + 10;
                c.HP = c.maxHP;
                c.attck = c.attck + 3;
                c.denfense = c.denfense + 2;
                c.denfending = false;
            }
            Random r = new Random();
            int enemyIndex = r.nextInt(enemyList.size());
            EnemyCharacter enemy = enemyList.get(enemyIndex);
            System.out.println(enemy.show());
            //战斗开始分隔符
            System.out.println("***********************");
            System.out.println("⚔" + "第" + count + "场战斗开始对手是：" + enemy.name);
            System.out.println("***********************");
            int round = 1;
            //内循环，和单个敌人战斗
            while (player.isAlive()){
                //我打敌人一下，
                //判断敌人血量是否为0，如果为0，结束当前战斗，继续跟下一个人战斗（结束循环，继续外循环）
                //敌人打我一下
                //判断我血量是否为0，如果为0，结束整个游戏
                //如果血量不为0，继续内循环，开始下一回合战斗
                System.out.println("***********************");
                System.out.println("⚔" + "第" + round + "回合开始");
                //打印敌我双方的血条
                System.out.println(getHealth(player.name, player.HP, player.maxHP));
                System.out.println(getHealth(enemy.name, enemy.HP, enemy.maxHP));
                //

            }



        }





    }

    //定义一个方法，把血条打印出来
    public String getHealth(String name, int HP, int maxHP){
        int barLenth = 20;
        //计算不同血量状态下一共打印多少个方块
        int filed = (int) (HP * barLenth / maxHP);

        StringBuilder sb = new StringBuilder();
        sb.append(name).append(":[");
        //利用循环拼接方块
        for (int i = 0; i < 20; i++) {
            if (i < filed){
                sb.append("█");
            }else {
                sb.append(" ");
            }
        }
        sb.append("] ").append(HP).append("/").append(maxHP).append(" HP");
        return sb.toString();

    }




    public HeroCharacter createPlayCharacter(String username){
        System.out.println("角色创建成功");
        System.out.println("您的角色名称为：" + username);

        int points = 20;
        System.out.println("您有" + points + "点属性点");
        System.out.println("请分配属性点");
        System.out.println("1.生命值(每点 + 10HP)");
        System.out.println("2.攻击力(每点 + 2ATK)");
        System.out.println("3.防御力(每点 + 1DEF)");

        Scanner sc = new Scanner(System.in);
        String[] attributes = {"生命值", "攻击力", "防御力"};

        int[]values = new int[3];

        for (int i = 0; i < attributes.length; i++) {
            System.out.println("分配点数到" + attributes[i] + "(当前剩余" + points + "点)");
            int input = sc.nextInt();;
            if (input < 0) {
                System.out.println("输入错误，默认分配0点");
                input = 0;
            }
            if (input > points) {
                System.out.println("输入错误，请重新输入,剩余属性点全部分配到" + attributes[i]);
                input = points;
            }
            values[i] = input;
            points = points - input;


        }

        HeroCharacter player = new HeroCharacter(
                username,//角色名字
                100 + values[0] * 10,//生命力
                10 + values[1] * 2,//攻击力
                0 + values[2] * 1//防御力
        );
        //添加玩家技能
        player.skillList.add("普通攻击");
        player.skillList.add("强力一击");
        player.skillList.add("生命汲取");
        return player;
    }







}
