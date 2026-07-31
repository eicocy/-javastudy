package com.eco.domain;



import java.util.ArrayList;
import java.util.List;

public class HeroCharacter extends Character{
    public ArrayList<String > skillList;



    public HeroCharacter(ArrayList<String> skillList) {
        super();
        skillList = new ArrayList<String>();
    }

    public HeroCharacter(String name, int HP, int attck, int denfense) {
        super(name, HP, attck, denfense);
        skillList = new ArrayList<>();
    }

    public String showSkill(){
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < skillList.size(); i++) {
            sb.append(skillList.get(i));
            if(i != skillList.size() - 1)
                sb.append(", ");
        }
        return sb.toString();
    }
}
