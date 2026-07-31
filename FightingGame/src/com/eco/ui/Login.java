package com.eco.ui;

import com.eco.domain.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Login {
    public void start() {
        System.out.println("游戏登陆注册界面打开了");

        ArrayList<User> list = new ArrayList<>();

        while (true) {
            System.out.println("🎮 欢迎来到Eco的文字格斗游戏 🎮");
            System.out.println("                             ");
            System.out.println("请选择操作:1.登陆2.注册3.退出");

            Scanner scanner = new Scanner(System.in);
            String choice = scanner.next();

            switch (choice) {
                case "1" -> login(list);
                case "2" -> register(list);
                case "3" -> {
                    System.out.println("用户选择了退出操作");
                    System.exit(0);
                }
                default -> System.out.println("无效的选择");
            }
        }


    }


    //注册
    public void register(ArrayList<User> list) {
        System.out.println("用户选择了注册操作");
        //1创建User对象（空参);
        User u = new User();
        //2键盘录入用户名
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("请输入用户名:");
            String username = scanner.next();
            //3校验用户名是否符合要求
            //u.setUsername;
            //长度是否在3-16位之间  只能由字母和数字组成，不能是纯数字
            if (!checkLen(3, 16, username)) {
                System.out.println("用户名长度必须在3-16位之间");
                continue;
            }
            if (!checkUsername(username)) {
                System.out.println("用户名只能由字母和数字组成，不能是纯数字");
                continue;
            }
            if (contains(list, username)) {
                System.out.println("用户名已存在,请重新输入");
                continue;
            }
            u.setUsername(username);
            break;
        }
        //4键盘录入密码
        while (true) {
            //校验密码是否符合要求

            System.out.println("请输入密码:");
            String password = scanner.next();
            System.out.println("请输入密码确认:");
            String password1 = scanner.next();
            //u.setPassword; 长度3-8位
            if (!checkLen(3, 8, password1)) {
                System.out.println("密码长度必须在3-8位之间");
                continue;
            }
            if (!checkPassword(password)) {
                System.out.println("密码必须由字母和数字组成，不能有其他字符");
                continue;
            }
            if (!password.equals(password1)) {
                System.out.println("两次输入的密码不一致");
                continue;
            }
            u.setPassword(password);
            break;
        }
        //5把User对象添加到集合中
        list.add(u);
        //6提示成功
        System.out.println("用户"+ u.getUsername() + "注册成功");
    }
    //统计字符串各种字符的个数
    public int[] getCount(String userinfo){
        int charCount = 0;
        int numCount = 0;
        int otherCount = 0;
        for (int i = 0; i < userinfo.length(); i++) {
            char c = userinfo.charAt(i);
            if (c >= 'a' && c <= 'z' || c >= 'A' && c <= 'Z') {
                charCount++;
            } else if (c >= '0' && c <= '9') {
                numCount++;
            } else {
                otherCount++;
            }
        }return new int[]{charCount, numCount, otherCount};
    }

    //登陆
    public void login(ArrayList<User> list) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入用户名:");
        String username = scanner.next();
        //判断用户名是否存在
        if (!contains(list, username)) {
            System.out.println("用户名"+ username + "未注册，请注册后再登陆");
            return;
        }
        int index = findIndex(list, username);
        User u = list.get(index);
        if(!u.isStatus()) {
            System.out.println("用户" + username + "已禁用，请联系管理员");
            return;
        }

        //用户继续输入验证码和密码

        String rightPassword = u.getPassword();
        for (int i = 0; i < 3; i++) {
            System.out.println("请输入密码：");
            String password = scanner.next();
            while (true) {
                System.out.println("请输入验证码：");
                String rightCode = getCode();
                System.out.println("验证码为：" + rightCode);
                String code = scanner.next();


                if(rightCode.equalsIgnoreCase(code)){
                    System.out.println("验证码正确");
                    break;
                }else {
                    System.out.println("验证码错误");
                    //如果验证码输入错误，需要重新生成一个新的验证码，并且让用户重新输入
                    continue;
                }
            }

            if(rightPassword.equals(password)){
                System.out.println("密码正确,登陆成功，游戏启动~");
                FightingGame fg = new FightingGame();
                fg.gameStart(username);


                break;
            }
            else {
                System.out.println("密码错误，请重新输入");
                if (i == 2){
                    u.setStatus(false);
                    System.out.println("当前帐号" + username + "密码错误次数过多，账号已锁定，请联系管理员");
                    return;
                }else{
                    System.out.println("还剩" + (2 - i) + "次机会");
                }
            }

        }
    }


    public boolean checkLen(int minLen, int maxLen, String str) {
        return str.length() >= minLen && str.length() <= maxLen;
    }

    public boolean checkUsername(String username) {
        int [] arr = getCount(username);
        return arr[0] > 0 && arr[1] >= 0 && arr[2] == 0;
    }

    public boolean contains(ArrayList<User> list, String username) {
        for (int i = 0; i < list.size(); i++) {
            User u = list.get(i);
            if (u.getUsername().equals(username)) {
                return true;
            }
        }
        return false;
    }

    //寻找集合中username所在的索引
    public int findIndex(ArrayList<User> list,String username){
        for (int i = 0; i < list.size(); i++) {
            User u = list.get(i);
            if (u.getUsername().equals(username)) {
                return i;
            }
        }
        return -1;
    }

    //校验密码是否符合要求

    public boolean checkPassword(String password) {
        int [] arr = getCount(password);
        return arr[0] > 0 && arr[1] > 0 && arr[2] == 0;
    }
    //生成验证码
    public static String getCode(){
        ArrayList<Character> list = new ArrayList<>();
        for (int i = 0; i < 26; i++){
            list.add((char)('a' + i));
            list.add((char)('A' + i));
        }
        Random r = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 4; i++) {

            int index = r.nextInt(list.size());
            char c = list.get(index);
            sb.append(c);

        }

        sb.append(r.nextInt(10));

        //数字位置任意
        char[] arr = sb.toString().toCharArray();
        int i = r.nextInt(arr.length);
        char temp = arr[i];
        arr[i] = arr[arr.length - 1];
        arr[arr.length - 1] = temp;
        return new String(arr);
    }
}