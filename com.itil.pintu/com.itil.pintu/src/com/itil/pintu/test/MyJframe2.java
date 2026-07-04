package com.itil.pintu.test;

import javax.swing.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

//鼠标监听
public class MyJframe2 extends JFrame implements MouseListener {

    public MyJframe2(){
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

        JButton jbg=new JButton("开始");
        jbg.setBounds(0,0,100,50);
        jbg.addMouseListener(this);

        this.getContentPane().add(jbg);

        this.setVisible(true);
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        System.out.println("单击");
    }

    @Override
    public void mousePressed(MouseEvent e) {
        System.out.println("按下不松");
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        System.out.println("松开");
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        System.out.println("划入");
    }

    @Override
    public void mouseExited(MouseEvent e) {
        System.out.println("划出");
    }
}
