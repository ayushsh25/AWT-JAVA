import java.awt.*;
class Awt1 extends Frame{
    //draw ok and cancel button

    Button b1,b2;
    Awt1(){
        b1= new Button("Ok");
        b2= new Button("CANCEL");
        add(b1);
        add(b2);
    }
    public static void main(String[] args) {
        
        Awt1 x = new Awt1();
        x.setSize(1000,300);
        x.setVisible(true);
        

    }
}