package zwierzeta;

import core.*;
import java.awt.Color;

public class Zolw extends Zwierze {
    public Zolw(int x, int y, Swiat swiat) {
        super(2, 1, x, y, swiat);
    }

    @Override
    public void kolizja(Organizm atakujacy) {
        if (atakujacy.getSila() < 5) {
            swiat.dodajLog("Atak " + atakujacy.getGatunek() + " zostaje odparty przez Zolwia na polu (" + (this.getX() + 1) + ", " + (this.getY() + 1) + ")");
            return;
        }
        super.kolizja(atakujacy);
    }

    @Override
    public void akcja() {
        if (random.nextInt(100) < 25) {
            super.akcja();
        }
    }

    @Override
    public void dodajPotomka(int x, int y) {
        swiat.dodajOrganizm(new Zolw(x, y, swiat));
    }

    @Override
    public String getGatunek() {
        return "Zolw";
    }

    @Override
    public Color getKolor() {
        return Color.GREEN;
    }
}