package zwierzeta;

import core.*;
import java.awt.Color;
import java.awt.Point;
import java.util.ArrayList;
import java.util.List;

public class Lis extends Zwierze {
    public Lis(int x, int y, Swiat swiat) {
        super(3, 7, x, y, swiat);
    }

    @Override
    public void akcja() {
        List<Point> wszystkiePola = swiat.getMozliwePola(this.x, this.y, 1);
        List<Point> bezpiecznePola = new ArrayList<>();

        for (Point pole : wszystkiePola) {
            Organizm sasiad = swiat.getOrganizmNaPolu(pole.x, pole.y);
            if (sasiad == null || sasiad.getSila() <= this.getSila()) {
                bezpiecznePola.add(pole);
            }
        }

        if (!bezpiecznePola.isEmpty()) {
            int los = random.nextInt(bezpiecznePola.size());
            zrobKrok(bezpiecznePola.get(los).x, bezpiecznePola.get(los).y);
        }
    }

    @Override
    public void dodajPotomka(int x, int y) {
        swiat.dodajOrganizm(new Lis(x, y, swiat));
    }

    @Override
    public boolean czyJestMiesozerny() {
        return true;
    }

    @Override
    public String getGatunek() {
        return "Lis";
    }

    @Override
    public Color getKolor() {
        return Color.RED;
    }
}