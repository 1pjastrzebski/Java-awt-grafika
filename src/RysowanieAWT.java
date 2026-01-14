import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;
import java.lang.reflect.Array;

import static java.lang.IO.println;

public class RysowanieAWT extends Frame {
    public RysowanieAWT() throws HeadlessException {
        setSize(1200,800);
        setVisible(true);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                super.windowClosing(e);
                System.exit(0);
            }
        });
    }

//    @Override
//    public void paint(Graphics g) {
//        g.setColor(Color.RED);
//        g.drawLine(50,50,200,50);
//        g.setColor(Color.MAGENTA);
//        g.fillOval(0,0,200,200);
//    }
    //wersja rozszerzona klasy
    @Override
    public void paint(Graphics g){
        super.paint(g);
        Graphics2D g2 = (Graphics2D) g;

//        Rectangle2D kwadrat = new Rectangle2D.Double(150,150,100,100);
//        g2.setColor(Color.gray);
//        g2.draw(kwadrat);
//
//        AffineTransform orginalna = g2.getTransform();
//        g2.rotate(Math.toRadians(45),200,200);
//        g2.draw(kwadrat);
//        g2.setTransform(orginalna);
//        kolo k = new kolo(300,300,100,Color.BLUE,true);
//        k.rysuj(g2);
        g2.setColor(Color.blue);
        polygon trojkat = new polygon(new int[]{200, 300, 300},Color.RED ,new int[]{200, 200, 300});
        trojkat.rysuj(g2);
        Rectangle2D k1 = new Rectangle2D.Double(200-100,200,100,100);
        g2.draw(k1);
        Rectangle2D k2 = new Rectangle2D.Double(300-100,200+100,100,100);
        g2.draw(k2);
        double przekatna = Math.sqrt((200 - 300) * (200 - 300) + (200 - 300) * (200 - 300)) / Math.sqrt(2); //matma nie matematykuje
        int przekatna_int = (int) Math.round(31.62277660168379);

        polygon k3 = new polygon(new int[]{200,300,200+przekatna_int,300-przekatna_int}, Color.BLUE,new int[]{200,300,200+przekatna_int,300-przekatna_int});
        k3.rysuj(g2);
    }
    static void main() {
        new RysowanieAWT();
    }
}
