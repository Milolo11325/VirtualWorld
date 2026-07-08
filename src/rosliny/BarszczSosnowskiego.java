package rosliny;

import core.*;
import zwierzeta.Zwierze;
import zwierzeta.CyberOwca;
import java.awt.Color;
import java.awt.Point;
import java.util.List;

public class BarszczSosnowskiego extends Roslina {
    public BarszczSosnowskiego(int x, int y, Swiat swiat) {
        super(10, x, y, swiat);
    }

    @Override
    public void akcja() {
        List<Point> sasiedniePola = swiat.getMozliwePola(getX(), getY(), 1);
        
        for (Point pole : sasiedniePola) {
            Organizm ofiara = swiat.getOrganizmNaPolu(pole.x, pole.y);

            if (ofiara != null && ofiara instanceof Zwierze) {
                if (!(ofiara instanceof CyberOwca)) {
                    ofiara.setCzyZyje(false);
                    swiat.dodajLog(ofiara.getGatunek() + " ponosi smierc w skutek oparzenia przez Barszcz Sosnowskiego");
                }
            }
        }
        super.akcja();
    }

    @Override
    public void kolizja(Organizm atakujacy) {
        if (atakujacy instanceof CyberOwca) {
            super.kolizja(atakujacy);
        } else {
            atakujacy.setCzyZyje(false);
            this.setCzyZyje(false);
        }
    }
    
    @Override
    public void dodajPotomka(int x, int y) {
        swiat.dodajOrganizm(new BarszczSosnowskiego(x, y, swiat));
    }

    @Override
    public String getGatunek() {
        return "BarszczSosnowskiego";
    }

    @Override
    public Color getKolor() {
        return Color.WHITE;
    }
}