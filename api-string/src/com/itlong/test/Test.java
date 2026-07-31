package com.itlong.test;

public class Test {
    public static void main(String[] args) {
         /*
         定义两个字符串，记录为非负整数，求他们的和
         输入"12395"和"123" 输出"12528"
         注意：如果数据过大，超出int的取值范围的情况



          */
        //1.定义两个字符串
        String str1 = "99999";
        String str2 = "99999";
        //2.把两个字符串的数据放入到int类型的数组里面
        int len = str1.length() > str2.length() ? str1.length() : str2.length();

        int[] arr1 = copyData(str1, len);
        int[] arr2 = copyData(str2, len);

        int[] sum = new int[len + 1];
        //定义一个变量表示进位；
        int num = 0;
        for (int i = arr1.length - 1; i >= 0; i--) {
            int temp = arr1[i] + arr2[i] + num;
            sum[i + 1] = temp % 10;
            //计算进位
            num = temp / 10;
        }
        //最终结果首位
        sum[0] = num;

        //拼接sum数组
        StringBuilder sb = new StringBuilder();
        if(sum[0] != 0){
            sb.append(sum[0]);

        }
        for (int i = 1; i < sum.length; i++) {
            sb.append(sum[i]);
        }


        System.out.println(ArrayUtil.arrayToString(arr1));
        System.out.println(ArrayUtil.arrayToString(arr2));
        System.out.println(sb.toString());

    }




            public static int[] copyData (String str,int len){
                //定义int类型的数组
                int[] arr = new int[len];
                //定义一个变量表示数组中应存入的位置
                int index = arr.length - 1;

                //把字符串中的数据放入到数组中
                for (int i = str.length() - 1; i >= 0; i--) {
                    char c = str.charAt(i);
                    int num = c - 48;
                    arr[index] = num;
                    index--;
                }
                return arr;
            }

        }
