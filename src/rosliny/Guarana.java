package rosliny;

import core.*;
import java.awt.Color;

public class Guarana extends Roslina {
    public Guarana(int x, int y, Swiat swiat) {
        super(0, x, y, swiat);
    }

    @Override
    public void kolizja(Organizm atakujacy) {
        atakujacy.zwiekszSila(3);
        super.kolizja(atakujacy);
        swiat.dodajLog("Sila " + atakujacy.getGatunek() + " zostala zwiekszona przez Guarane");
    }

    @Override
    public void dodajPotomka(int x, int y) {
        swiat.dodajOrganizm(new Guarana(x, y, swiat));
    }

    @Override
    public String getGatunek() {
        return "Guarana";
    }

    @Override
    public Color getKolor() {
        return Color.RED;
    }
}