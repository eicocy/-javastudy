package com.itlong.oopextendstest3;

public class Test {
        public static void main(String[] args) {
        /*
        第一代
        利用手机打电话
        第二代
        打电话，发短信
        第三代
        打电话升级为视频童话，发短信，打电话






         */
        FirstGenerationPhone phone1 = new FirstGenerationPhone();
        phone1.call();

        SecondGenerationPhone phone2 = new SecondGenerationPhone();
        phone2.call();
        phone2.sendText();

        ThirdGenerationPhone phone3 = new ThirdGenerationPhone();
        phone3.call();
        phone3.sendText();
        phone3.playphone();


        }


}
