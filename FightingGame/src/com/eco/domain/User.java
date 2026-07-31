package com.eco.domain;

import java.util.Random;

public class User {
    private String id;
    private String username;
    private String password;
    private boolean status;

    public User() {
        id = createID();
        status = true;
    }

    public User(String id, String username, String password, boolean status) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.status = true;
    }
    //写一个方法随机生成ID 格式为Eco+5位数字的随机数
    public String createID(){
        StringBuilder sb = new StringBuilder("Eco");
        Random r = new Random();
        for (int i = 0; i < 5; i++) {
            sb.append(r.nextInt(10));
        }
        return sb.toString();
    }


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }
}
