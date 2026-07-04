package com.itil.pintu.test;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class Test2 {
    public static void main(String[] args) {
        JFrame frame=new JFrame();
        //设置宽高
        frame.setSize(680,780);
        //设置标题
        frame.setTitle("演示");
        //居中
        frame.setLocationRelativeTo(null);
        //置顶
        frame.setAlwaysOnTop(true);
        //终止运行
        frame.setDefaultCloseOperation(3);

        frame.setLayout(null);

        //创建按钮（点击方式为鼠标左键或空格）
        JButton jbg=new JButton("点击");
        jbg.setBounds(0,0,100,50);
        //按钮添加动作监听
        //当按钮被点击时触发该行为
        //jbg.addActionListener(new MyActionListener());
        //因为类MyActionListener类只会被使用一次，采用匿名内部类方法
        jbg.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("开始!");
            }
        });
        frame.getContentPane().add(jbg);

        frame.setVisible(true);
    }
}
