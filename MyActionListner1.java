import java.awt.*;
import java.awt.event.*;

public class MyActionListner1 extends Frame implements ActionListener{
    Button b1;
    Label l1;
    TextField t1;
    MyActionListner1(){
        
         setLayout(null);
         l1 = new Label("Number:");
         l1.setBounds(50,100,100,30);
         add(l1);
         t1 = new TextField();
         t1.setBounds(160,100,150,30);
         add(t1);
         b1 = new Button("OK");
         b1.setBounds(120,160,80,30);
         add(b1);

       
         b1.addActionListener(this);
        
    }
    public static void main(String[] args) {
        MyActionListner1 x = new MyActionListner1();
        x.setSize(500,500);
        x.setVisible(true);
    }
    public void actionPerformed(ActionEvent e){
        if(e.getSource() == b1){
            int a = Integer.parseInt(t1.getText());
            if(a%2 == 0){
                System.out.println("The number is even number "+a);
            }
            else{
                System.out.println("The number is odd number "+a);
            }
        }
    }   
}    