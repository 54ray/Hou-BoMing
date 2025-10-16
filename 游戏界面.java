package 拼图游戏代码;

import javax.swing.*;
import javax.swing.border.BevelBorder;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.Random;

public class 游戏界面 extends JFrame implements KeyListener , ActionListener {
    int Data[][] = new int[3][3];

    int x = 0;
    int y = 0;//标记空白模块的坐标

    int[][] 赢的条件 = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 0},
    };


    int 步数 = 0;

    JMenuItem 妈妈桑 = new JMenuItem("妈妈桑");
/*    JMenuItem 三角洲策划 = new JMenuItem("三角洲策划");*/

    JMenuItem 再来一局 = new JMenuItem("再来一局");
    JMenuItem 重新登录 = new JMenuItem("重新登录");
    JMenuItem 退出游戏 = new JMenuItem("退出游戏");

    JMenuItem 公众号 = new JMenuItem("公众号");


    public 游戏界面(){
        初始化界面();

        主菜单();

        打乱图片随机数组();

        图片();

        this.setVisible(true);
    }


    private void 打乱图片随机数组() {
        int indox = 0;
        int[] 顺序 = {0,1,2,3,4,5,6,7,8};
        Random r = new Random();

        for (int i = 0; i < 顺序.length ; i++) {
            int index = r.nextInt(顺序.length);
            int temp = 顺序[i];
            顺序[i]=顺序[index];
            顺序[index]=temp;
        }

        for (int i = 0; i < 顺序.length; i++) {
            if (顺序[i] == 0){
                x = i/3;
                y = i%3;
            }
            Data[i/3][i%3] = 顺序[i];
        }
/*        for (int i = 0; i < Data.length ; i++) {
            for (int j = 0; j < Data[i].length ; j++) {
                Data[i][j] = 顺序[indox];
                indox++;
            }
        }*/
    }

    private void 图片() {
        this.getContentPane().removeAll();


        if (赢()){
            ImageIcon 获胜图片 = new ImageIcon("图片\\获胜\\获胜1.png");
            JLabel 获胜 = new JLabel(获胜图片);
            获胜.setBounds(230,160,150,150);
            this.getContentPane().add(获胜);
        }

        JLabel 步数计算 = new JLabel("步数:"+步数);
        步数计算.setBounds(50,30,100,20);
        this.getContentPane().add(步数计算);


        for (int i = 0; i <3 ; i++) {
            for (int j = 0; j <3 ; j++) {
                int num = Data[i][j];
                JLabel 容器=new JLabel(new ImageIcon("图片\\妈妈桑拼图\\"+num+".png"));
                容器.setBounds(105 *j+145, 105 * i+160, 105, 105);

                //添加边框
                容器.setBorder(new BevelBorder(1));
                this.getContentPane().add(容器);



            }
        }

        ImageIcon 游戏背景图片 = new ImageIcon("图片\\背景图\\背景图.png");
        JLabel 游戏背景 = new JLabel(游戏背景图片);
        游戏背景.setBounds(0,0,600,650);
        this.getContentPane().add(游戏背景);


        this.setLocationRelativeTo(null);
        this.getContentPane().repaint();
    }

    private void 主菜单() {
        JMenuBar 主菜单 = new JMenuBar();

        JMenu 功能 = new JMenu("功能");
        JMenu 关于我们 = new JMenu("关于我们");

        功能.add(再来一局);
        功能.add(重新登录);
        功能.add(退出游戏);

        关于我们.add(公众号);

        //添加事件
        再来一局.addActionListener(this);
        重新登录.addActionListener(this);
        退出游戏.addActionListener(this);
        公众号.addActionListener(this);

        主菜单.add(功能);
        主菜单.add(关于我们);

        this.setJMenuBar(主菜单);
    }

    private void 初始化界面() {
        this.setSize(605,680);
        this.setAlwaysOnTop(true);
        this.setTitle("拼图游戏");
        this.setLocationRelativeTo(null);//居中
        this.setDefaultCloseOperation(2);
        this.setLayout(null);
        this.addKeyListener(this);
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        int 按键 = e.getKeyCode();
        // JSystem.out.println(按键);//查看需要按的按键是数字几
        if(按键 == 65){
            this.getContentPane().removeAll();
            JLabel 原图 = new JLabel(new ImageIcon("图片\\原图\\妈妈桑.png" ));
            原图.setBounds(145,160 ,315,315);
            this.getContentPane().add(原图);


            ImageIcon 游戏背景图片 = new ImageIcon("图片\\背景图\\背景图.png");
            JLabel 游戏背景 = new JLabel(游戏背景图片);
            游戏背景.setBounds(0,0,600,650);
            this.getContentPane().add(游戏背景);
            this.getContentPane().repaint();
        }

    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (赢()){
            return;
        }

//判断上下左右
        int 按键 = e.getKeyCode();
        if (按键 == 37){
            System.out.println("向左移动");
            if (y == 2){
                return;
            }
            Data[x][y] = Data[x][y+1];
            Data[x][y+1] = 0;
            y++;

            步数++;
            图片();
        }else if (按键 == 38){
            System.out.println("向上移动");
            if (x == 2){
                return;
            }
            Data[x][y] = Data[x+1][y];
            Data[x+1][y] = 0;
            x++;

            步数++;
            图片();
        }else if (按键 == 39){
            System.out.println("向右移动");
            if (y == 0){
                return;
            }
            Data[x][y] = Data[x][y-1];
            Data[x][y-1] = 0;
            y--;

            步数++;
            图片();
        }else if (按键 == 40){
            System.out.println("向下移动");
            if (x == 0){
                return;
            }
            Data[x][y] = Data[x-1][y];
            Data[x-1][y] = 0;
            x--;

            步数++;
            图片();
        }else if (按键 == 65) {
            图片();
        }else if (按键 == 87){
            Data = new int[][]{
                    {1, 2, 3},
                    {4, 5, 6},
                    {7, 8, 0},
            };
            图片();
            }
        }
        public boolean 赢(){
            for (int i = 0; i <Data.length ; i++) {
                for (int j = 0; j <Data[i].length; j++) {
                    if (Data[i][j] != 赢的条件[i][j]){
                        return false;
                    }

                }
                
            }
            return true;
        }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object 点击对象 = e.getSource();//获取点击对象

        if (点击对象 == 再来一局){
            System.out.println("再来一局");

            步数 = 0;

            打乱图片随机数组();

            图片();

        }else if (点击对象 == 重新登录){
            System.out.println("重新登录");

            this.setVisible(false);

            new 登录界面();

        }else if (点击对象 == 退出游戏){
            System.out.println("退出游戏");

            System.exit(0);

        }else if (点击对象 == 公众号){
            System.out.println("公众号");

            JDialog 游戏公众号 = new JDialog();

            JLabel 二维码 = new JLabel(new ImageIcon("图片\\公众号\\二维码.jpeg"));
            二维码.setBounds(0,0,300,400);
            游戏公众号.getContentPane().add(二维码);
            游戏公众号.setSize(400,500);
            游戏公众号.setAlwaysOnTop(true);
            游戏公众号.setLocationRelativeTo(null);
            游戏公众号.setModal(true);//无法进行其余操作
            游戏公众号.setVisible(true);
        }
    }
}
