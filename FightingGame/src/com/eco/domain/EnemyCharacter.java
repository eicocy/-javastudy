package com.eco.domain;

public class EnemyCharacter extends Character{
    public String skill;
    public boolean denfending;

    public EnemyCharacter(){
    }



    public EnemyCharacter(String name, int HP,int attck, int denfense, String skill) {
        super(name, HP, attck, denfense);
        this.skill = skill;
    }

    @Override
    public void takeDamage(int damage) {
        //处于防御状态，伤害减半
        if(denfending){
            //伤害减半
            damage = damage / 2 > 1 ? damage / 2 : 1;
        }
        super.takeDamage(damage);
    }




}
