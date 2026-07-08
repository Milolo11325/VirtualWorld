package zwierzeta;

import core.*;

import java.awt.Point;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

public abstract class Zwierze extends Organizm {
    protected static final Random random = new Random();

    public Zwierze(int sila, int inicjatywa, int x, int y, Swiat swiat) {
        super(sila, inicjatywa, x, y, swiat);
    }

    @Override
    public void akcja() {
        List<Point> mozliweRuchy = swiat.getMozliwePola(this.x, this.y, 1);
        if (!mozliweRuchy.isEmpty()) {
            int los = random.nextInt(mozliweRuchy.size());
            zrobKrok(mozliweRuchy.get(los).x, mozliweRuchy.get(los).y);
        }
    }

    @Override
    public void kolizja(Organizm atakujacy) {
        if (this.getClass().equals(atakujacy.getClass())) {
            List<Point> wolne = swiat.getWolnePola(this.x, this.y, 1);
            List<Point> wolneAtakujacego = swiat.getWolnePola(atakujacy.getX(), atakujacy.getY(), 1);

            List<Point> wszystkieWolne = new ArrayList<>(wolne);
            wszystkieWolne.addAll(wolneAtakujacego);

            // Odpowiednik C++ std::unique -> filtrujemy zduplikowane punkty
            wszystkieWolne = wszystkieWolne.stream()
                                           .distinct()
                                           .collect(Collectors.toList());

            if (!wszystkieWolne.isEmpty()) {
                int los = random.nextInt(wszystkieWolne.size());
                this.dodajPotomka(wszystkieWolne.get(los).x, wszystkieWolne.get(los).y);
                swiat.dodajLog("Narodzil sie nowy " + this.getGatunek() + " na (" + (this.getX() + 1) + ", " + (this.getY() + 1) + ")");
            }
            return;
        } else {
            if (atakujacy.getSila() >= this.getSila()) {
                this.setCzyZyje(false);
                atakujacy.setX(this.getX());
                atakujacy.setY(this.getY());
                swiat.dodajLog(atakujacy.getGatunek() + " (sila: " + atakujacy.getSila() + ") pokonuje " + this.getGatunek() + " (sila: " + this.getSila() + ") na polu (" + (this.getX() + 1) + ", " + (this.getY() + 1) + ")");
            } else {
                atakujacy.setCzyZyje(false);
                swiat.dodajLog(atakujacy.getGatunek() + " (sila: " + atakujacy.getSila() + ") zostaje pokonany przez " + this.getGatunek() + " (sila: " + this.getSila() + ") na polu (" + (this.getX() + 1) + ", " + (this.getY() + 1) + ")");
            }
        }
    }

    protected void zrobKrok(int doceloweX, int doceloweY) {
        Organizm ofiara = swiat.getOrganizmNaPolu(doceloweX, doceloweY);
        if (ofiara != null) {
            ofiara.kolizja(this);
        } else {
            setX(doceloweX);
            setY(doceloweY);
        }
    }
}