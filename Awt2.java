import java.awt.*;
class Awt2 extends Frame{
//using awt to draw ok and cancel button using grid layout
    Button b1,b2;
    Awt2(){
        b1= new Button("Ok");
        b2= new Button("CANCEL");
        add(b1);
        add(b2);
        GridLayout g = new GridLayout(1,2);
        setLayout(g);
    }
    public static void main(String[] args) {
        
        Awt2 x = new Awt2();
        x.setSize(1000,300);
        x.setVisible(true);
        

    }   
}
