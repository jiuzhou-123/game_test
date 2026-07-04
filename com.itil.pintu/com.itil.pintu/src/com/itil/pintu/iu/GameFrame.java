package com.itil.pintu.iu;

import javax.swing.*;
import javax.swing.border.BevelBorder;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.Objects;
import java.util.Random;

public class GameFrame extends JFrame implements KeyListener, ActionListener {

    int[][] data=new int[4][4];
    //游戏界面
    int x=0,y=0;//记录空白块所在的位

    int[][] win=new int[][]{
            {1,2,3,4},
            {5,6,7,8},
            {9,10,11,12},
            {13,14,15,0}
    };

    //功能键下的项目
    JMenuItem replayItem = new JMenuItem("重新游戏");
    JMenuItem reLoginItem = new JMenuItem("重新登录");
    JMenuItem closeItem = new JMenuItem("关闭游戏");
    JMenuItem gong = new JMenuItem("公众号");

    public GameFrame() {
        //初始化桌面
        IntiFrame();

        //初始化菜单
        InitMenu();

        //打乱数据照片
        InitData();

        //初始化照片
        InitImage();

        this.setVisible(true);

    }



    //打乱数据照片
    private void InitData() {//初始化数据照片
        int[] tempArr = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15};
        Random r = new Random();
        //打乱数据
        for (int i = 0; i < tempArr.length; i++) {
            int index=r.nextInt(tempArr.length);
            int temp=tempArr[i];
            tempArr[i]=tempArr[index];
            tempArr[index]=temp;
        }


        //放入二维数据
        int index=0;
        for(int j=0;j<4;j++) {
            for (int k = 0; k < 4; k++) {
                if(tempArr[index]==0) {
                    x = j;
                    y = k;
                }
                data[j][k] = tempArr[index];
                index++;
            }
        }
    }


    //判断是否胜利
    public boolean victory(){
        for(int i=0;i<4;i++){
            for(int j=0;j<4;j++){
                if(data[i][j]!=win[i][j])
                    return false;
            }
        }
        return true;
    }

    int step=0;//步数统计

    //初始化照片
    private void InitImage() {
        //创建ImageIco对象
        this.getContentPane().removeAll(); //清除原始所有图片

        //设置胜利图标
        if(victory()){
            ImageIcon win=new ImageIcon("D:\\idea2024_2.16\\untitled2_16\\com.itil.pintu\\com.itil.pintu\\image\\katong\\seccess2.png");
            JLabel wla=new JLabel(win);
            wla.setBounds(273,380,255,117);
            this.getContentPane().add(wla);

        }
        for (int i = 0; i <= 3; i++) {
            for (int j = 0; j <= 3; j++) {
                    int num = data[i][j];
                    //创建一个JLabel对象（管理容器）
                    JLabel jLabel = new JLabel(new ImageIcon("D:\\idea2024_2.16\\untitled2_16\\com.itil.pintu\\com.itil.pintu\\image\\katong\\" + num + ".jpg"));

                    //设置图片位置
                    jLabel.setBounds(j * 150 + 73, i * 150 + 123, 150, 150);

                    //添加每张图片的边框
                    jLabel.setBorder(new BevelBorder(1));

                    this.getContentPane().add(jLabel);



            }
        }

        //统计步数
        JLabel steplabel = new JLabel("步数："+step);
        steplabel.setBounds(0,0,100,20);
        this.getContentPane().add(steplabel);

        //初始化背景图
        ImageIcon bg=new ImageIcon("D:\\idea2024_2.16\\untitled2_16\\com.itil.pintu\\com.itil.pintu\\image\\bg.png");
        JLabel jbg=new JLabel(bg);
        jbg.setBounds(0,0,742,798);
        this.getContentPane().add(jbg);


        //重新刷新
        this.getContentPane().repaint();
    }

    //初始化界面
    private void IntiFrame() {
        //展示界面宽和高
        this.setSize(750,820);

        //设置标题
        this.setTitle("拼图单机版 v1.0");

        //居中
        this.setLocationRelativeTo(null);

        //置顶
        this.setAlwaysOnTop(true);

        //终止运行
        this.setDefaultCloseOperation(3);

        this.setLayout(null);

        //添加键盘监控活动
        this.addKeyListener(this);
    }

    //初始化菜单
    private void InitMenu(){

        //初始化菜单
        //整个菜单
        JMenuBar menuBar = new JMenuBar();

        //菜单中的两个功能键
        JMenu function=new JMenu("功能");
        JMenu about=new JMenu("关于我们");

        //添加
        function.add(replayItem);
        function.add(reLoginItem);
        function.add(closeItem);
        about.add(gong);
        menuBar.add(function);
        menuBar.add(about);

        replayItem.addActionListener(this);
        reLoginItem.addActionListener(this);
        closeItem.addActionListener(this);
        gong.addActionListener(this);

        this.setJMenuBar(menuBar);

    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    //按住不松时加载完整图片
    @Override
    public void keyPressed(KeyEvent e) {
        int code=e.getKeyCode();
        if(code==65){
            this.getContentPane().removeAll(); //清除界面所有图片
            ImageIcon all=new ImageIcon("D:\\idea2024_2.16\\untitled2_16\\com.itil.pintu\\com.itil.pintu\\image\\katong\\all.png");
            JLabel jla=new JLabel(all);
            jla.setBounds(73,123,335,325);
            this.getContentPane().add(jla);

            ImageIcon bg=new ImageIcon("D:\\idea2024_2.16\\untitled2_16\\com.itil.pintu\\com.itil.pintu\\image\\bg.png");
            JLabel jbg=new JLabel(bg);
            jbg.setBounds(0,0,742,798);
            this.getContentPane().add(jbg);

            this.setVisible(true);

            //重新刷新
            this.getContentPane().repaint();
        }
    }



   //释放按键时触发
    @Override
    public void keyReleased(KeyEvent e) {
        int code=e.getKeyCode();
        //System.out.println("code:"+code);  输出键盘字符对应整数

        if(victory()){
            return;
        }

        if(code==37){//向左移动 逻辑:将0号和左边图片交换,即纵坐标不变，横坐标减1
            //异常情况:空白块在最右边
            if(y==3){
                return;
            }
            int temp=data[x][y];
            data[x][y]=data[x][y+1];
            data[x][y+1]=temp;
            y++;
            step++;
            InitImage();
        }
        if(code==38){//向上移动
            //异常:空白块在最下方
            if(x==3){
                return;
            }
            int temp=data[x][y];
            data[x][y]=data[x+1][y];
            data[x+1][y]=temp;
            x++;
            step++;
            InitImage();
        }
        if(code==39){//向右移动
            //异常:空白块在最左方
            if(y==0){
                return;
            }
            int temp=data[x][y];
            data[x][y]=data[x][y-1];
            data[x][y-1]=temp;
            y--;
            step++;
            InitImage();

        }
        if(code==40){//向下移动
            //异常:空白块在最上方
            if(x==0){
                return;
            }
            int temp=data[x][y];
            data[x][y]=data[x-1][y];
            data[x-1][y]=temp;
            x--;
            step++;
            InitImage();//向左移动

        }
        else if(code==65){ //松开A时恢复原始
            this.getContentPane().removeAll();
            InitImage();

        }
        else if(code==87){//快速通关
            data=new int[][]{
                    {1,2,3,4},
                    {5,6,7,8},
                    {9,10,11,12},
                    {13,14,15,0}
            };
            InitImage();
        }
    }

    //功能键添加方法监听
    @Override
    public void actionPerformed(ActionEvent e) {
        Object source=e.getSource();
        if(source==replayItem){//重新游戏
            //step清零
            step=0;
            //打乱顺序
            InitData();
            //重新加载图片
            InitImage();

        }else if(source==closeItem){//关闭游戏
            System.exit(0);

        }else if(source==gong){//公众号
            JDialog jd=new JDialog();//弹窗对象
            JLabel gong=new JLabel(new ImageIcon("D:\\idea2024_2.16\\untitled2_16\\com.itil.pintu\\com.itil.pintu\\image\\gong.png"));
            gong.setBounds(0,0,255,251);
            jd.getContentPane().add(gong);
            jd.setSize(300,300);
            jd.setAlwaysOnTop(true);//置顶
            jd.setLocationRelativeTo(null);//居中
            jd.setModal(true);//若不关闭则无法进行下面操作
            jd.setVisible(true);//显示

        }else if(source==reLoginItem){//重新登陆
            //关闭当前界面
            this.setVisible(false);
            //加载登录界面
            new LoginFrame();
        }
    }
}

//SELECT 密码 FROM user TABLE WHERE name="zhangsan"