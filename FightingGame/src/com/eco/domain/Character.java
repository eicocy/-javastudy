package com.eco.domain;

public class Character {
    public String name;
    public int HP;
    public int maxHP;
    public int attck;
    public int denfense;

    public Character(){
    }

    public Character(String name, int HP, int attck, int denfense) {
        this.name = name;
        this.HP = HP;
        this.maxHP = HP;
        this.attck = attck;
        this.denfense = denfense;
    }
    public boolean isAlive(){
        return HP > 0;
    }


    //恢复血量
    //形参：具体回复多少血

    public void heal(int amount){
        HP += amount;
        if(HP > maxHP){
            HP = maxHP;
        }
    }

    public void takeDamage(int damage){
        HP = HP - damage;
        if (HP < 0){
            HP = 0;
        }
    }

    //展示人物属性

    public String show(){
        return "名称：" + name + "【当前血量：" + HP + " 攻击：" + attck + " 防御：" + denfense + "】";
    }

}
