import java.awt.*;

public class polygon {
    private int[] x;
    private int[] y;
    private Color kolor;

    public polygon(int[] y, Color kolor, int[] x) {
        this.y = y;
        this.kolor = kolor;
        this.x = x;
    }
    public void rysuj(Graphics2D g2){
        Polygon ksztalt = new Polygon();
        g2.setColor(kolor);
        for (int i = 0; i < x.length; i++){
            ksztalt.addPoint(x[i],y[i]);
        }
        g2.drawPolygon(ksztalt);
    }
}
