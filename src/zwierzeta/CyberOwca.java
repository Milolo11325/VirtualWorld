package zwierzeta;

import core.*;
import rosliny.BarszczSosnowskiego;
import java.awt.Color;
import java.util.List;

public class CyberOwca extends Zwierze {
    public CyberOwca(int x, int y, Swiat swiat) {
        super(11, 4, x, y, swiat);
    }

    @Override
    public void akcja() {
        List<Organizm> organizmy = swiat.getWszystkieOrganizmy();
        Organizm najblizszyBarszcz = null;
        int najmniejszyDystans = swiat.getSzerokosc() + swiat.getWysokosc() + 1;

        for (Organizm org : organizmy) {
            if (org.getCzyZyje() && org instanceof BarszczSosnowskiego) {
                BarszczSosnowskiego barszcz = (BarszczSosnowskiego) org;
                int dystansX = Math.abs(this.getX() - barszcz.getX());
                int dystansY = Math.abs(this.getY() - barszcz.getY());
                int dystansCalkowity = dystansX + dystansY;

                if (dystansCalkowity < najmniejszyDystans) {
                    najmniejszyDystans = dystansCalkowity;
                    najblizszyBarszcz = barszcz;
                }
            }
        }

        if (najblizszyBarszcz != null) {
            int doceloweX = this.getX();
            int doceloweY = this.getY();

            if (this.getX() < najblizszyBarszcz.getX()) {
                doceloweX++;
            } else if (this.getX() > najblizszyBarszcz.getX()) {
                doceloweX--;
            } else if (this.getY() < najblizszyBarszcz.getY()) {
                doceloweY++;
            } else if (this.getY() > najblizszyBarszcz.getY()) {
                doceloweY--;
            }

            zrobKrok(doceloweX, doceloweY);
        } else {
            super.akcja();
        }
    }

    @Override
    public void dodajPotomka(int x, int y) {
        swiat.dodajOrganizm(new CyberOwca(x, y, swiat));
    }

    @Override
    public String getGatunek() {
        return "CyberOwca";
    }

    @Override
    public Color getKolor() {
        return Color.MAGENTA;
    }
}