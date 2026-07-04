package com.itil.pintu.iu;

import javax.swing.*;

public class RegisterFrame extends JFrame {
    public RegisterFrame() {
        this.setSize(488,430);

        //设置标题
        this.setTitle("拼图 注册");

        //居中
        this.setLocationRelativeTo(null);

        //置顶
        this.setAlwaysOnTop(true);

        //终止运行
        this.setDefaultCloseOperation(3);

        this.setVisible(true);
    }
}
