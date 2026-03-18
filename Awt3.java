import java.awt.*;
class Awt3 extends Frame{

    //using awt to draw calculator
    Label l1,l2;
    TextField t1,t2;
    Button b1,b2;
    Awt3(){
        l1= new Label("Num");
        l2= new Label("Num");
        t1= new TextField();
        t2= new TextField();
        b1= new Button("+");
        b2= new Button("-");
        add(l1);
        add(l2);
        add(t1);
        add(t2);
        add(b1);
        add(b2);
        GridLayout g = new GridLayout(3,2);
        setLayout(g);
    }
    public static void main(String[] args) {
        
        Awt3 x = new Awt3();
        x.setSize(1000,500);
        x.setVisible(true);
        

    }   
}
