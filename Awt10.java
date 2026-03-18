import java.awt.*;

public class Awt10 extends Frame {
    TextField t1, t2, t3;
    Button b4;
    Label l1, l2, l3;

    Awt10() {
        setLayout(null);

        l1 = new Label("Name");
        l1.setBounds(50, 50, 80, 30);
        add(l1);

        t1 = new TextField();
        t1.setBounds(50, 90, 350, 30);
        add(t1);

        l2 = new Label("Roll no.");
        l2.setBounds(50, 130, 50, 30);
        add(l2);

        t2 = new TextField();
        t2.setBounds(50, 170, 175, 30);
        add(t2);

        l3 = new Label("Phone no.");
        l3.setBounds(220, 130, 80, 30);
        add(l3);

        t3 = new TextField();
        t3.setBounds(225, 170, 175, 30);
        add(t3);

        b4 = new Button("Save");
        b4.setBounds(120, 230, 200, 30);
        add(b4);
    }

    public static void main(String[] args) {
        Awt10 obj = new Awt10();
        obj.setSize(450, 300);
        obj.setTitle("AWT Form Example");
        obj.setVisible(true);
    }
}