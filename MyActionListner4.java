import java.awt.*;
import java.awt.event.*;

public class MyActionListner4 extends Frame implements ActionListener{
    Button b1;
    Label l1,l2;
    TextField t1,t2;
    MyActionListner4(){
        
         setLayout(null);
         l1 = new Label("Number:");
         l1.setBounds(50,100,100,30);
         add(l1);
         t1 = new TextField();
         t1.setBounds(160,100,150,30);
         add(t1);
         b1 = new Button("OK");
         b1.setBounds(200,200,80,30);
         

         l2 = new Label("Result");
         l2.setBounds(50,150,100,30);
         add(l2);
         t2 = new TextField();
         t2.setBounds(160,150,150,30);
         add(t2);
         add(b1);

       
         b1.addActionListener(this);
        
    }
    public static void main(String[] args) {
        MyActionListner4 x = new MyActionListner4();
        x.setSize(500,500);
        x.setVisible(true);
    }
    public void actionPerformed(ActionEvent e){
        if(e.getSource() == b1){
            int a = Integer.parseInt(t1.getText());
            if(a%2 == 0){
                t2.setText("even");
            }
            else{
                t2.setText("odd");
            }
        }
    }   
}    