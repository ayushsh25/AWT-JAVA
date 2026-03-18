import java.awt.*;
import javax.swing.*;

class Swing extends JFrame{

    //using awt to draw calculator
    JLabel l1,l2;
    JTextField t1,t2;
    JButton b1,b2;
    Swing(){
        l1= new JLabel("Num");
        l2= new JLabel("Num");
        t1= new JTextField();
        t2= new JTextField();
        b1= new JButton("+");
        b2= new JButton("-");
        add(l1);
        add(l2);
        add(t1);
        add(t2);
        add(b1);
        add(b2);
        GridLayout g = new GridLayout(3,2);
        setLayout(g);
    }
    public static void main(String[] args) {
        
        Awt3 x = new Awt3();
        x.setSize(1000,500);
        x.setVisible(true);
        

    }   
}
