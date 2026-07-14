package com.hakoniwa3d;

import java.awt.FlowLayout;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import javax.swing.JButton;
import javax.swing.JFrame;



public class App implements KeyListener, MouseListener, MouseMotionListener {


    static int[][] map = {
        {0,0,0,0,0,0,0,0,0},
        {0,0,0,0,0,0,0,0,0},
        {0,0,0,0,0,0,0,0,0},
        {0,0,0,0,0,0,0,0,0},
        {0,0,0,0,0,0,0,0,0},
        {0,0,0,0,0,0,0,0,0},
        {0,0,0,0,0,0,0,0,0},
        {0,0,0,0,0,0,0,0,0},
        {0,0,0,0,0,0,0,0,0},                                                                                                
    };
    static int[] location = {0,0,0};
    static int money = 2500;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Hakoniwa3D");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        

        frame.setLayout(new FlowLayout());

        App detector = new App();
        JButton button_farm = new JButton("農場！");
        JButton button_factory = new JButton("工場！");
        JButton button_leveling = new JButton("整地！");


        button_farm.addActionListener(e -> {
            make_farm(location[0], location[1]);
            frame.requestFocusInWindow(); 
        });
        button_factory.addActionListener(e -> {
            make_factory(location[0], location[1]);
            frame.requestFocusInWindow();
        });
        button_leveling.addActionListener(e -> {
            leveling(location[0], location[1]);
            frame.requestFocusInWindow();
        });


        frame.add(button_farm);
        frame.add(button_factory);
        frame.add(button_leveling);

        frame.addKeyListener(detector);
        frame.addMouseListener(detector);
        frame.addMouseMotionListener(detector);

        frame.setFocusable(true);
        frame.setVisible(true);
    }

    public static void make_farm(int x, int y){
        if (map[x][y] == 1){
            map[x][y] = 3;
        }
        money -= 100;
        System.out.println("農場を作りました。残金: " + money);
    }    
    public static void make_factory(int x, int y){
        if (map[x][y] == 1){
            map[x][y] = 4;
        }
        money -= 100;
        System.out.println("工場を作りました。残金: " + money);
    }
    public static void leveling(int x, int y){
        map[x][y] = 1;
        money -= 20;
        System.out.println("整地しました。残金: " + money);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int keyCode = e.getKeyCode();
        if (keyCode == KeyEvent.VK_UP || keyCode == KeyEvent.VK_W) {
            if (location[1] > 0) {
                location[1]--;
                System.out.println("上に移動: X=" + location[0] + ", Y=" + location[1]);
            } else {
                System.out.println("これ以上上には進めねぇよ！");
            }
        }

        if (keyCode == KeyEvent.VK_DOWN || keyCode == KeyEvent.VK_S) {
            if (location[1] < 8) {
                location[1]++;
                System.out.println("下に移動: X=" + location[0] + ", Y=" + location[1]);
            } else {
                System.out.println("これ以上下には進めねぇよ！");
            }
        }        
        
        // 【左 / A】 X座標（location[0]）を減らす
        if (keyCode == KeyEvent.VK_LEFT || keyCode == KeyEvent.VK_A) {
            if (location[0] > 0) {
                location[0]--;
                System.out.println("左に移動: X=" + location[0] + ", Y=" + location[1]);
            } else {
                System.out.println("これ以上左には進めねぇよ！");
            }
        }
        
        // 【右 / D】 X座標（location[0]）を増やす（マップの最大横幅は 9 なのでインデックスは 8 まで）
        if (keyCode == KeyEvent.VK_RIGHT || keyCode == KeyEvent.VK_D) {
            if (location[0] < 8) {
                location[0]++;
                System.out.println("右に移動: X=" + location[0] + ", Y=" + location[1]);
            } else {
                System.out.println("これ以上右には進めねぇよ！");
            }
        }                       
    }



    @Override public void keyTyped(KeyEvent e) {}
    @Override public void keyReleased(KeyEvent e) {}

    @Override public void mouseClicked(MouseEvent e) {}
    @Override public void mousePressed(MouseEvent e) {}
    @Override public void mouseReleased(MouseEvent e) {}
    @Override public void mouseEntered(MouseEvent e) {}
    @Override public void mouseExited(MouseEvent e) {}

    @Override public void mouseMoved(MouseEvent e) {}
    @Override public void mouseDragged(MouseEvent e) {}
}
