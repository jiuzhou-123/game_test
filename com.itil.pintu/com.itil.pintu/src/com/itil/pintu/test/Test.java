package com.itil.pintu.test;

import java.util.Random;

//打乱数据
public class Test {
    public static void main(String[] args) {
        int[] tempArr = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15};
        Random r = new Random();
        //打乱数据
        for (int i = 0; i < tempArr.length; i++) {
            int index=r.nextInt(tempArr.length);
            int temp=tempArr[i];
            tempArr[i]=tempArr[index];
            tempArr[index]=temp;
        }
        //放入二维数组
        int[][] data=new int[4][4];
        int index=0;
        for(int j=0;j<4;j++) {
            for (int k = 0; k < 4; k++) {
                data[j][k] = tempArr[index];
                index++;
            }
        }
        //输出二维数组数据
        for(int j=0;j<4;j++) {
            for (int k = 0; k < 4; k++) {
                System.out.print(data[j][k]+" ");
            }
            System.out.print("\n");
        }
    }
}

