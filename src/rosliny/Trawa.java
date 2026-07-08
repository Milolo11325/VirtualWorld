package rosliny;

import core.*;
import java.awt.Color;

public class Trawa extends Roslina {
    public Trawa(int x, int y, Swiat swiat) {
        super(0, x, y, swiat);
    }

    @Override
    public void kolizja(Organizm atakujacy) {
        if (atakujacy.czyJestMiesozerny()) {
            atakujacy.setX(this.getX());
            atakujacy.setY(this.getY());
        } else {
            super.kolizja(atakujacy);
        }
    }

    @Override
    public void dodajPotomka(int x, int y) {
        swiat.dodajOrganizm(new Trawa(x, y, swiat));
    }

    @Override
    public String getGatunek() {
        return "Trawa";
    }

    @Override
    public Color getKolor() {
        return Color.GREEN;
    }
}