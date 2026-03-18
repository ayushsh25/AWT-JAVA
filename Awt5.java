import java.awt.*;
class Awt5 extends Frame{
    Label l1;
    Choice c1;
    Button b1;
    Awt5(){
        l1 = new Label("Branch");
        c1 = new Choice();
        c1.add("CSE");
        c1.add("IT");
        c1.add("Mechanical");
        b1 = new Button("Click here");
        GridLayout g = new GridLayout(2,2);
        setLayout(g);
        add(l1);
        add(c1);
        add(b1);
    }

    public static void main(String[] args) {
        Awt5 m = new Awt5();
        m.setVisible(true);
        m.setSize(500,500);
    }
}