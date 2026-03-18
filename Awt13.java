import java.awt.*;
public class Awt13 extends Frame {
    Label l1,l2;
    TextField t1,t2;
    Button b1,b2,b3,b4;

    Awt13(){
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
    }
    public static void main(String[] args) {
        Awt13 x = new Awt13();
        x.setVisible(true);
        x.setSize(500,500);
        x.setTitle("SUM OF TWO NUMBER");
    }
}
