package com.itil.pintu.test;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class MyJframe extends JFrame implements ActionListener {

    //创建两个按钮
    JButton jbg1=new JButton("开始!");
    JButton jbg2=new JButton("结束!");

    public MyJframe(){
        //设置宽高
        this.setSize(680, 780);
        //设置标题
        this.setTitle("演示");
        //居中
        this.setLocationRelativeTo(null);
        //置顶
        this.setAlwaysOnTop(true);
        //终止运行
        this.setDefaultCloseOperation(3);

        this.setLayout(null);



        //初始化按钮
        jbg1.setBounds(0,0,100,50);
        jbg2.setBounds(100,0,100,50);

        jbg1.addActionListener(this);
        jbg2.addActionListener(this);

        this.getContentPane().add(jbg1);
        this.getContentPane().add(jbg2);

        this.setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object obj=e.getSource();
        if(obj==jbg1){
            jbg1.setBounds(0,0,200,100);
        }
        else if(obj==jbg2){
            Random r=new Random();
            jbg2.setLocation(r.nextInt(500),r.nextInt(500));
        }
    }
}
