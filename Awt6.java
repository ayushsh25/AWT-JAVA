import java.awt.*;
class Awt6 extends Frame {
    Button b1;
    Label l1,l2;
    TextField t1,t2;
    Awt6(){
        l1= new Label("Name");
        l2= new Label("Mobile no.");
        t1= new TextField();
        t2= new TextField();
        b1= new Button("OK");
        
        add(l1);
        add(t1);
        add(l2);
        add(t2);
        add(b1);
        
        GridLayout g = new GridLayout(3,2);
        setLayout(g);
    }
    public static void main(String[] args) {
        Awt6 m = new Awt6();
        m.setVisible(true);
        m.setSize(500,500); 
    }   
}
