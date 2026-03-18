import java.awt.*;
import java.awt.event.*;

public class MyActionListner2 extends Frame implements ActionListener{
    Button b1;
    Label l1,l2;
    TextField t1,t2;
    MyActionListner2(){
        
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

        b1 = new Button("OK");
        b1.setBounds(140,200,80,30);
        add(b1);
    
       
         b1.addActionListener(this);
        
    }
    public static void main(String[] args) {
        MyActionListner2 x = new MyActionListner2();
        x.setSize(500,500);
        x.setVisible(true);
    }
    public void actionPerformed(ActionEvent e){
        if(e.getSource() == b1){
            int a = Integer.parseInt(t1.getText());
            int b = Integer.parseInt(t2.getText());
            int c = a + b;
            System.out.println("the sum is "+c);
        }
    }   
}    