package com.longen.enumtest;

public class enumtest1 {
    public static void main(String[] args) {
    /*
        枚举

        电商项目中，订单状态只有以下6条，请编写代码实现
        待支付  PATMENT_PENDING
        处理中  PROCESSING
        已发货  SHIPPED
        配送中  OUT_FOR_DELIVERY
        已送达  DELIVERED
        已取下  CANCELLED



     */

        OrderState o1 = OrderState.PATMENT_PENDING;
        System.out.println(o1.getName());

        //匹配
//        switch (o1){
//            case PATMENT_PENDING -> System.out.println("待支付");
//            case PROCESSING -> System.out.println("处理中");
//            case SHIPPED -> System.out.println("已发货");
//            case OUT_FOR_DELIVERY -> System.out.println("配送中");
//            case DELIVERED -> System.out.println("已送达");
//            case CANCELLED -> System.out.println("已取下");
//        }

        //values和valuesof的使用；
        OrderState[] orderStates = OrderState.values();
        for (OrderState orderState : orderStates) {
            System.out.println(orderState.getName());
        }
        System.out.println(OrderState.valueOf("PATMENT_PENDING").getName());



    }
}
