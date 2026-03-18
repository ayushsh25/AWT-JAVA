import java.awt.*;
class Awt4 extends Frame{
    //draw the checkbox using awt
    Checkbox c1,c2,c3;
    Button b1,b2;
    Awt4(){
        c1=new Checkbox("c++");
        c2= new Checkbox("c");
        c3= new Checkbox("java");
        b1= new Button("ok");
    
        add(c1);
        add(c2);
        add(c3);
        add(b1);
        GridLayout g = new GridLayout(4,1);
        setLayout(g);


    }
    public static void main(String[] args) {
        Awt4 x = new Awt4();
        x.setSize(1000,500);
        x.setVisible(true);
    }
}