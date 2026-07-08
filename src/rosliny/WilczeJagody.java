package rosliny;

import core.*;
import java.awt.Color;

public class WilczeJagody extends Roslina {
    public WilczeJagody(int x, int y, Swiat swiat) {
        super(99, x, y, swiat);
    }

    @Override
    public void kolizja(Organizm atakujacy) {
        super.kolizja(atakujacy);
        atakujacy.setCzyZyje(false);
        swiat.dodajLog(atakujacy.getGatunek() + " ponosi smierc w skutek zatrucia przez Wilcze Jagody");
    }

    @Override
    public void dodajPotomka(int x, int y) {
        swiat.dodajOrganizm(new WilczeJagody(x, y, swiat));
    }

    @Override
    public String getGatunek() {
        return "WilczeJagody";
    }

    @Override
    public Color getKolor() {
        return Color.MAGENTA;
    }
}