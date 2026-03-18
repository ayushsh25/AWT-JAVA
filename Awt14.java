import java.awt.*;
public class Awt14 extends Frame {
    Label l1,l2;
    Button b1;
    TextField t1,t2;
    Awt14(){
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

    }
    public static void main(String[] args) {
        Awt14 a = new Awt14();
        a.setVisible(true);
        a.setSize(500,500);
        a.setTitle("ODD and EVEN");
    }
    
}
