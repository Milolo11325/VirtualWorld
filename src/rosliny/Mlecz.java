package rosliny;

import core.*;
import java.awt.Color;

public class Mlecz extends Roslina {
    public Mlecz(int x, int y, Swiat swiat) {
        super(0, x, y, swiat);
    }

    @Override
    public void akcja() {
        for (int i = 0; i < 3; ++i) {
            super.akcja();
        }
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
        swiat.dodajOrganizm(new Mlecz(x, y, swiat));
    }

    @Override
    public String getGatunek() {
        return "Mlecz";
    }

    @Override
    public Color getKolor() {
        return Color.YELLOW;
    }
}