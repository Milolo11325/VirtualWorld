package rosliny;

import java.awt.Point;
import java.util.List;
import java.util.Random;

import core.*;

public abstract class Roslina extends Organizm {
    private static final Random random = new Random();

    public Roslina(int sila, int x, int y, Swiat swiat) {
        super(sila, 0, x, y, swiat);
    }

    @Override
    public void akcja() {
        if (random.nextInt(100) < 5) {
            List<Point> wolneMiejsca = swiat.getWolnePola(this.getX(), this.getY(), 1);
            
            if (!wolneMiejsca.isEmpty()) {
                int los = random.nextInt(wolneMiejsca.size());
                this.dodajPotomka(wolneMiejsca.get(los).x, wolneMiejsca.get(los).y);
                swiat.dodajLog("Roslina " + this.getGatunek() + " rozsiala sie na polu (" + (wolneMiejsca.get(los).x + 1) + ", " + (wolneMiejsca.get(los).y + 1) + ")");
            }
        }
    }

    @Override
    public void kolizja(Organizm atakujacy) {
        this.setCzyZyje(false);
        atakujacy.setX(this.getX());
        atakujacy.setY(this.getY());
        swiat.dodajLog(atakujacy.getGatunek() + " zjada " + this.getGatunek() + " na polu (" + (this.getX() + 1) + ", " + (this.getY() + 1) + ")");
    }
}