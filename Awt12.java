import java.awt.*;
public class Awt12 extends Frame {
    Label l1,l2;
    TextField t1,t2;
    Button b1;

    Awt12(){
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
    }
    public static void main(String[] args) {
        Awt12 x = new Awt12();
        x.setVisible(true);
        x.setSize(500,500);
        x.setTitle("SUM OF TWO NUMBER");
    }
}
