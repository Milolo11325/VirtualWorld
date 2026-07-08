package zwierzeta;

import core.*;
import java.awt.Color;

public class Czlowiek extends Zwierze {
    private int kierunekX = 0;
    private int kierunekY = 0;
    private int turyUmiejetnosci = 0;
    private int cooldownUmiejetnosci = 0;

    public Czlowiek(int x, int y, Swiat swiat) {
        super(5, 4, x, y, swiat);
    }

    public void setKierunek(int dx, int dy) {
        this.kierunekX = dx;
        this.kierunekY = dy;
    }

    public void aktywujUmiejetnosc() {
        if (turyUmiejetnosci == 0 && cooldownUmiejetnosci == 0) {
            turyUmiejetnosci = 5;
            swiat.dodajLog("Czlowiek aktywuje specjalna umiejetnosc (Szybkosc Antylopy)!");
        }
    }

    @Override
    public void akcja() {
        int zasieg = 1;

        if (turyUmiejetnosci > 0) {
            if (turyUmiejetnosci > 2) {
                zasieg = 2;
            } else {
                if (random.nextInt(100) < 50) {
                    zasieg = 2;
                }
            }
            turyUmiejetnosci--;

            if (turyUmiejetnosci == 0) {
                cooldownUmiejetnosci = 5;
            }
        } else if (cooldownUmiejetnosci > 0) {
            cooldownUmiejetnosci--;
        }

        if (kierunekX != 0 || kierunekY != 0) {
            int doceloweX = getX() + (kierunekX * zasieg);
            int doceloweY = getY() + (kierunekY * zasieg);

            if (doceloweX >= 0 && doceloweX < swiat.getSzerokosc() && doceloweY >= 0 && doceloweY < swiat.getWysokosc()) {
                zrobKrok(doceloweX, doceloweY);
            } else if (zasieg == 2) {
                // Jeśli zasięg wynosił 2, ale wypadł poza mapę, próbujemy chociaż z zasięgiem 1
                doceloweX = getX() + kierunekX;
                doceloweY = getY() + kierunekY;
                if (doceloweX >= 0 && doceloweX < swiat.getSzerokosc() && doceloweY >= 0 && doceloweY < swiat.getWysokosc()) {
                    zrobKrok(doceloweX, doceloweY);
                }
            }
            kierunekX = 0;
            kierunekY = 0;
        }
    }

    @Override
    public void dodajPotomka(int x, int y) {
        // Człowiek się nie rozmnaża
    }

    @Override
    public String getGatunek() {
        return "Czlowiek";
    }

    @Override
    public Color getKolor() {
        return Color.CYAN;
    }

    @Override
    public boolean czyJestMiesozerny() {
        return true;
    }
}