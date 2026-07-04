package com.itil.pintu.test;

import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class MyJframe3 extends JFrame implements KeyListener {
    public MyJframe3() {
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

        this.addKeyListener(this);

        this.setVisible(true);
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        System.out.println("按下");
    }

    @Override
    public void keyReleased(KeyEvent e) {
        System.out.println("松开");
        int code=e.getKeyCode();
        if(code==65){
            System.out.println("按下的是a");
        }
        if(code==66){
            System.out.println("按下的是b");
        }
    }
}
