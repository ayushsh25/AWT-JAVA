import java.awt.*;
class Awt8 extends Frame{

    //using choice in awt//
    Label l1,l2;
    Choice c1,c2;
    Button b1;
    Awt8(){
        l1 = new Label("Branch");
        b1 = new Button("OK");
        l2 = new Label("Roll no.");
        //first choice//

        c1 = new Choice();
        c1.add("CSE");
        c1.add("IT");
        c1.add("Mechanical");

        //second choice //

        c2 = new Choice();
        for(int i=1 ; i<=100 ; i++){
            c2.add(i+"");
        }
        GridLayout g = new GridLayout(3,1);
        setLayout(g);
        add(l1);
        add(c1);
        add(l2);
        add(c2);
        add(b1);
        
    }

    public static void main(String[] args) {
        Awt8 m = new Awt8();
        m.setVisible(true);
        m.setSize(500,500);
    }
}