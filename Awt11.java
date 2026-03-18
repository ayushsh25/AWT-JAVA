import java.awt.*;
public class Awt11 extends Frame {
    Label l1;
    Button b1;
    TextField t1;
    Awt11(){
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
    }
    public static void main(String[] args) {
        Awt11 a = new Awt11();
        a.setVisible(true);
        a.setSize(500,500);
        a.setTitle("ODD and EVEN");
    }
    
}
