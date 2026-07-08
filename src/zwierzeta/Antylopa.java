package zwierzeta;

import core.*;
import java.awt.Color;
import java.awt.Point;
import java.util.List;

public class Antylopa extends Zwierze {
    public Antylopa(int x, int y, Swiat swiat) {
        super(4, 4, x, y, swiat);
    }

    @Override
    public void akcja() {
        List<Point> mozliwe = swiat.getMozliwePola(this.x, this.y, 2);
        if (!mozliwe.isEmpty()) {
            int los = random.nextInt(mozliwe.size());
            zrobKrok(mozliwe.get(los).x, mozliwe.get(los).y);
        }
    }

    @Override
    public void kolizja(Organizm atakujacy) {
        if (this.getClass().equals(atakujacy.getClass())) {
            super.kolizja(atakujacy);
            return;
        }

        if (random.nextInt(100) < 50) {
            List<Point> wolnePola = swiat.getWolnePola(this.x, this.y, 1);

            if (!wolnePola.isEmpty()) {
                int los = random.nextInt(wolnePola.size());
                int stareX = this.getX();
                int stareY = this.getY();
                
                this.setX(wolnePola.get(los).x);
                this.setY(wolnePola.get(los).y);
                
                atakujacy.setX(stareX);
                atakujacy.setY(stareY);

                swiat.dodajLog("Antylopa ucieka z pola (" + (this.getX() + 1) + ", " + (this.getY() + 1) + ") przed " + atakujacy.getGatunek());
                return;
            }
        }
        super.kolizja(atakujacy);
    }

    @Override
    public void dodajPotomka(int x, int y) {
        swiat.dodajOrganizm(new Antylopa(x, y, swiat));
    }

    @Override
    public String getGatunek() {
        return "Antylopa";
    }

    @Override
    public Color getKolor() {
        return Color.YELLOW;
    }
}