import java.awt.*;
import java.awt.event.*;

public class MyActionListner6 extends Frame implements ActionListener{
    Button b1,b2,b3,b4,b5,b6,b7,b8,b9;
    int t =1;
    MyActionListner6(){

        setLayout(null);
        b1 = new Button();
        b1.setBounds(100, 100, 50, 30);
        add(b1);
        b2 = new Button();
        b2.setBounds(170, 100, 50, 30);
        add(b2);
        b3 = new Button();
        b3.setBounds(240, 100, 50, 30);
        add(b3);
        b4 = new Button();
        b4.setBounds(100, 150, 50, 30);
        add(b4);
        b5 = new Button();
        b5.setBounds(170, 150, 50, 30);
        add(b5);
        b6 = new Button();
        b6.setBounds(240, 150, 50, 30);
        add(b6);
        b7 = new Button();
        b7.setBounds(100, 200, 50, 30);
        add(b7);
        b8 = new Button();
        b8.setBounds(170, 200, 50, 30);
        add(b8);
        b9 = new Button();
        b9.setBounds(240, 200, 50, 30);
        add(b9);
        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
        b5.addActionListener(this);
        b6.addActionListener(this);
        b7.addActionListener(this);
        b8.addActionListener(this);
        b9.addActionListener(this);
    }
    public static void main(String[] args) {
        MyActionListner6 x = new MyActionListner6();
        x.setSize(500,500);
        x.setVisible(true);
        x.setTitle("Tic-Tac-Toe");
    }

    //game will be restart//
    public void restart(){
        b1.setLabel("");
        b2.setLabel("");
        b3.setLabel("");
        b4.setLabel("");
        b5.setLabel("");
        b6.setLabel("");
        b7.setLabel("");
        b8.setLabel("");
        b9.setLabel("");
        t =1;
    }

    public void actionPerformed(ActionEvent e){
        
        if(e.getSource() == b1){
            if(b1.getLabel().length() == 0){
                if(t%2 == 1){
                    b1.setLabel("*");
                }
                else{
                    b1.setLabel("0");
                }
                t++;
            }
        }
        if(e.getSource() == b2){
            if(b2.getLabel().length() == 0){
                if(t%2 == 1){
                    b2.setLabel("*");
                }
                else{
                    b2.setLabel("0");
                }
                t++;
            }
        }
        if(e.getSource() == b3){
            if(b3.getLabel().length() == 0){
                if(t%2 == 1){
                    b3.setLabel("*");
                }
                else{
                    b3.setLabel("0");
                }
                t++;
            }
        }
        if(e.getSource() == b4){
            if(b4.getLabel().length() == 0){
                if(t%2 == 1){
                    b4.setLabel("*");
                }
                else{
                    b4.setLabel("0");
                }
                t++;
            }
        }
        if(e.getSource() == b5){
            if(b5.getLabel().length() == 0){
                if(t%2 == 1){
                    b5.setLabel("*");
                }
                else{
                    b5.setLabel("0");
                }
                t++;
            }
        }
        if(e.getSource() == b6){
            if(b6.getLabel().length() == 0){
                if(t%2 == 1){
                    b6.setLabel("*");
                }
                else{
                    b6.setLabel("0");
                }
                t++;
            }
        }
        if(e.getSource() == b7){
            if(b7.getLabel().length() == 0){
                if(t%2 == 1){
                    b7.setLabel("*");
                }
                else{
                    b7.setLabel("0");
                }
                t++;
            }
        }
        if(e.getSource() == b8){
            if(b8.getLabel().length() == 0){
                if(t%2 == 1){
                    b8.setLabel("*");
                }
                else{
                    b8.setLabel("0");
                }
                t++;
            }
        }
        if(e.getSource() == b9){
            if(b9.getLabel().length() == 0){
                if(t%2 == 1){
                    b9.setLabel("*");
                }
                else{
                    b9.setLabel("0");
                }
            }
            t++;
        }
        String a1 = b1.getLabel();
        String a2 = b2.getLabel();
        String a3 = b3.getLabel();
        String a4 = b4.getLabel();
        String a5 = b5.getLabel();
        String a6 = b6.getLabel();
        String a7 = b7.getLabel();
        String a8 = b8.getLabel();
        String a9 = b9.getLabel();

        //player 1st winner//
        if((a1.equals("*") && a2.equals("*") && a3.equals("*")) || (a4.equals("*") && a5.equals("*") && a6.equals("*")) || (a7.equals("*") && a8.equals("*") && a9.equals("*")) ||(a1.equals("*") && a5.equals("*") && a9.equals("*")) ||(a3.equals("*") && a5.equals("*") && a7.equals("*")) || (a1.equals("*") && a4.equals("*") && a7.equals("*")) || (a3.equals("*") && a6.equals("*") && a9.equals("*"))){
            System.out.println("player 1st winner");
            restart();
        }
        //player 2nd winner//
        else if((a1.equals("0") && a2.equals("0") && a3.equals("0")) || (a4.equals("0") && a5.equals("0") && a6.equals("0")) || (a7.equals("0") && a8.equals("0") && a9.equals("0")) ||(a1.equals("0") && a5.equals("0") && a9.equals("0")) ||(a3.equals("0") && a5.equals("0") && a7.equals("0")) || (a1.equals("0") && a4.equals("0") && a7.equals("0")) || (a3.equals("0") && a6.equals("0") && a9.equals("0"))){
            System.out.println("player 2nd winner");
            restart();
        }
        //draw//
        else if(t == 10){
            System.out.println("draw");
            restart();
        }
    }
}        
        
        