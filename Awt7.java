import java.awt.*;
class Awt7 extends Frame{
    //draw the radiobox using awt
    Checkbox r1,r2;
    CheckboxGroup Cbg;
    Awt7(){
        Cbg = new CheckboxGroup();
        r1 = new Checkbox("Male",Cbg,false);
        r2= new Checkbox("Female",Cbg,false);

    
        add(r1);
        add(r2);
        GridLayout g = new GridLayout(2,1);
        setLayout(g);


    }
    public static void main(String[] args) {
        Awt7 x = new Awt7();
        x.setSize(500,200);
        x.setVisible(true);
    }
}