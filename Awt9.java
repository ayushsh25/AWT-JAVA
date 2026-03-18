import java.awt.*;
class Awt9 extends Frame{
    Button b1,b2,b3,b4,b5,b6,b7,b8;
    Awt9(){
        GridLayout g = new GridLayout(5, 1);
        setLayout(null);
        b1=new Button("1");
        b1.setBounds(100,80,300,30);
        b2=new Button("2");
        b2.setBounds(100,120,150,30);
        b3=new Button("3");
        b3.setBounds(250,120,150,30);
        b4=new Button("4");
        b4.setBounds(100,160,300,30);
        b5=new Button("5");
        b5.setBounds(100,200,100,30);
        b6=new Button("6");
        b6.setBounds(200,200,100,30);
        b7=new Button("7");
        b7.setBounds(300,200,100,30);
        b8=new Button("8");
        b8.setBounds(100,240,300,30);
        add(b1);
        add(b2);
        add(b3);
        add(b4);
        add(b5);
        add(b6);
        add(b7);
        add(b8);
    }

    public static void main(String[] args) {
        Awt9 x=new Awt9();
        x.setSize(500,350);
        x.setVisible(true);
    }
}