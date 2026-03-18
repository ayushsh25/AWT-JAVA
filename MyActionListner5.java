import java.awt.*;
import java.awt.event.*;

public class MyActionListner5 extends Frame implements ActionListener{
    Button b1,b2,b3,b4;
    Label l1,l2,l3;
    TextField t1,t2,t3;
    MyActionListner5(){

        setLayout(null);
        l1 = new Label("Number 1:");
        l1.setBounds(50,100,100,30);
        add(l1);
        t1 = new TextField();
        t1.setBounds(160,100,150,30);
        add(t1);
        
        l2 = new Label("Number 2:");
        l2.setBounds(50,150,100,30);
        add(l2);
        t2 = new TextField();
        t2.setBounds(160,150,150,30);
        add(t2);

        l3 = new Label("Result");
        l3.setBounds(50,200,100,30);
        add(l3);
        t3 = new TextField();
        t3.setBounds(160,200,150,30);
        add(t3);

        b1 = new Button("+");
        b1.setBounds(50,250,80,30);
        add(b1);

        b2 = new Button("-");
        b2.setBounds(200,250,80,30);
        add(b2);

        b3 = new Button("*");
        b3.setBounds(50,300,80,30);
        add(b3);

        b4 = new Button("/");
        b4.setBounds(200,300,80,30);
        add(b4);

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
    }
    public static void main(String[] args) {
        MyActionListner5 x = new MyActionListner5();
        x.setSize(500,500);
        x.setVisible(true);
    }
    public void actionPerformed(ActionEvent e){
            int a = Integer.parseInt(t1.getText());
            int b = Integer.parseInt(t2.getText());
        if(e.getSource() == b1){
            int add = a + b;
            t3.setText("add= "+add);
        }
        if(e.getSource() == b2){    
            int sub = a - b;
            t3.setText("subtract ="+sub);
        }
        if(e.getSource() == b3){
            int mul = a * b;
            t3.setText("multiply = "+mul);
        }
        if(e.getSource() == b4){
            int div = a / b;
            t3.setText("divide = "+div);
        }
    }
}        
            
           
    
   
    
