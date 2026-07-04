package com.itil.pintu.iu;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Objects;

public class LoginFrame extends JFrame implements ActionListener {

    //创建一个集合存贮一个正确的用户和密码
    /* static ArrayList<User> list=new ArrayList<>();
    static{
        list.add(new User("zhangsan","123"));
    }*/
    JButton denglu=new JButton();
    JButton zhuce=new JButton();
    JLabel yan;
    JLabel juser;
    JLabel keyname;
    String code=Testcode.code(4);
    JTextField yann;
    JPasswordField key;
    JTextField username;

    public LoginFrame() {

        IntiFrame();

        IntiImage();

        this.setVisible(true);
    }

    private void IntiFrame() {

        this.setSize(520,600);

        //设置标题
        this.setTitle("拼图 登录");

        //居中
        this.setLocationRelativeTo(null);

        //置顶
        this.setAlwaysOnTop(true);

        //终止运行
        this.setDefaultCloseOperation(3);
    }

    //初始化登陆界面图片
    private void IntiImage(){
        //添加用户
        juser=new JLabel(new ImageIcon("D:\\idea2024_2.16\\untitled2_16\\com.itil.pintu\\com.itil.pintu\\image\\username.png"));
        juser.setBounds(60,150,150,100);
        this.getContentPane().add(juser);
        //添加用户名输入框
        username=new JTextField();
        username.setBounds(180,185,200,30);
        this.getContentPane().add(username);

        //添加密码
        keyname=new JLabel(new ImageIcon("D:\\idea2024_2.16\\untitled2_16\\com.itil.pintu\\com.itil.pintu\\image\\key.png"));
        keyname.setBounds(60,200,150,100);
        this.getContentPane().add(keyname);
        //添加密码输入框
        key=new JPasswordField();
        key.setBounds(180,235,200,30);
        this.getContentPane().add(key);

        //添加验证码
        yan=new JLabel(new ImageIcon("D:\\idea2024_2.16\\untitled2_16\\com.itil.pintu\\com.itil.pintu\\image\\yanzheng.png"));
        yan.setBounds(60,250,150,100);
        this.getContentPane().add(yan);
        //添加验证码输入框
        yann=new JTextField();
        yann.setBounds(180,285,100,30);
        this.getContentPane().add(yann);

        //添加正确验证码

        JLabel showcode=new JLabel();
        showcode.setText(code);
        showcode.setBounds(300,285,100,30);
        this.getContentPane().add(showcode);

        //添加按钮
        //登录按钮

        denglu.setBounds(100,410,100,50);
        denglu.setIcon(new ImageIcon("D:\\idea2024_2.16\\untitled2_16\\com.itil.pintu\\com.itil.pintu\\image\\denglu.png"));
        denglu.setBorderPainted(false);  //去除默认边框和填充效果
        denglu.setContentAreaFilled(false);
        denglu.addActionListener(this);
        this.getContentPane().add(denglu);
        //注册按钮

        zhuce.setBounds(300,410,100,50);
        zhuce.setIcon(new ImageIcon("D:\\idea2024_2.16\\untitled2_16\\com.itil.pintu\\com.itil.pintu\\image\\zhuce.png"));
        zhuce.setBorderPainted(false);
        zhuce.setContentAreaFilled(false);
        zhuce.addActionListener(this);
        this.getContentPane().add(zhuce);

        //添加背景
        ImageIcon bg=new ImageIcon("D:\\idea2024_2.16\\untitled2_16\\com.itil.pintu\\com.itil.pintu\\image\\background.png");
        JLabel label1=new JLabel(bg);
        label1.setBounds(0,0,519,559);
        this.getContentPane().add(label1);

    }

    //点击登录或注册按钮
    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==denglu){
            //登录按钮：1、验证验证码2、验证用户名3、验证密码

            if(Objects.equals(yann.getText(), code)){
                if(Objects.equals(username.getText(), "zhangsan") || Objects.equals(username.getText(), "lisi")){
                    char[] keychar= key.getPassword();
                    String keys=new String(keychar);
                    if(Objects.equals(keys,"123456")){

                            this.setVisible(false);
                            new GameFrame();
                    } else {System.out.println("错误111");wrongin();}
                }else {System.out.println("错误222"+" "+username.getText());wrongin();}
            }else {System.out.println("错误333"+" "+yann.getText()+" "+code);wrongin();}

        }else if(e.getSource()==zhuce){
            this.setVisible(false);
            new RegisterFrame();
        }


    }

    //弹窗：输入错误
    public void wrongin() {
        JDialog wrong=new JDialog();
        JLabel lab = new JLabel(new ImageIcon("D:\\idea2024_2.16\\untitled2_16\\com.itil.pintu\\com.itil.pintu\\image\\wrong.png"));
        lab.setBounds(0,0,418,109);
        wrong.getContentPane().add(lab);
        wrong.setSize(430,120);
        wrong.setAlwaysOnTop(true);//置顶
        wrong.setLocationRelativeTo(null);//居中
        wrong.setModal(true);//若不关闭无法进行后续操作
        wrong.setVisible(true);
        code=Testcode.code(4);//重新生成验证码

    }
}
