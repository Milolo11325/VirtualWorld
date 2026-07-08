package zwierzeta;

import core.*;
import java.awt.Color;

public class Wilk extends Zwierze {
    public Wilk(int x, int y, Swiat swiat) {
        super(9, 5, x, y, swiat);
    }

    @Override
    public void dodajPotomka(int x, int y) {
        swiat.dodajOrganizm(new Wilk(x, y, swiat));
    }

    @Override
    public boolean czyJestMiesozerny() {
        return true;
    }

    @Override
    public String getGatunek() {
        return "Wilk";
    }

    @Override
    public Color getKolor() {
        return Color.BLUE;
    }
}