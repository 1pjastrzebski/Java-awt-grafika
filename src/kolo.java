import java.awt.*;
import java.awt.geom.Ellipse2D;

public class kolo {
    private double x;
    private  double y;
    private  double r;
    private Color kolor;
    private boolean wypelnienie;

    public kolo(double x, double y, double r, Color kolor, boolean wypelnienie) {
        this.x = x;
        this.y = y;
        this.r = r;
        this.kolor = kolor;
        this.wypelnienie = wypelnienie;
    }
    public void rysuj(Graphics2D g2){
        g2.setColor(kolor);
        Ellipse2D ellipse = new Ellipse2D.Double(x-r,y-r,r*2,r*2);
        if (wypelnienie){
            g2.fill(ellipse);
        }else{
            g2.draw(ellipse);
        }
    }
}
