import java.awt.*;
import java.awt.event.*;

public class MyActionListner3 extends Frame implements ActionListener{
    Button b1,b2,b3,b4;
    Label l1,l2;
    TextField t1,t2;
    MyActionListner3(){
        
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

        b1 = new Button("+");
        b1.setBounds(50,200,80,30);
        add(b1);

        b2 = new Button("-");
        b2.setBounds(200,200,80,30);
        add(b2);

        b3 = new Button("*");
        b3.setBounds(50,250,80,30);
        add(b3);

        b4 = new Button("/");
        b4.setBounds(200,250,80,30);
        add(b4);
    
       
        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
    }
    public static void main(String[] args) {
        MyActionListner3 x = new MyActionListner3();
        x.setSize(500,500);
        x.setVisible(true);
    }
    public void actionPerformed(ActionEvent e){
            int a = Integer.parseInt(t1.getText());
            int b = Integer.parseInt(t2.getText());
        if(e.getSource() == b1){
            int add = a + b;
            System.out.println("the sum is "+add);
        }
        if(e.getSource() == b2){    
            int sub = a - b;
            System.out.println("the subtract is "+sub);
        }
        if(e.getSource() == b3){
            int mul = a * b;
            System.out.println("the multiply is "+mul);
        }
        if(e.getSource() == b4){
            int div = a / b;
            System.out.println("the division is "+div);
        }
    }
}        
            
           
    
   
    