package zwierzeta;

import core.*;
import java.awt.Color;

public class Owca extends Zwierze {
    public Owca(int x, int y, Swiat swiat) {
        super(4, 4, x, y, swiat);
    }

    @Override
    public void dodajPotomka(int x, int y) {
        swiat.dodajOrganizm(new Owca(x, y, swiat));
    }

    @Override
    public String getGatunek() {
        return "Owca";
    }

    @Override
    public Color getKolor() {
        return Color.WHITE;
    }
}