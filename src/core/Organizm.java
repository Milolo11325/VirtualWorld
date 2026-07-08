package core;
import java.awt.Color;

public abstract class Organizm {
    protected int sila;
    protected int inicjatywa;
    protected int x;
    protected int y;
    protected int wiek;
    protected Swiat swiat;
    protected boolean czyZyje = true;

    public Organizm(int sila, int inicjatywa, int x, int y, Swiat swiat) {
        this.sila = sila;
        this.inicjatywa = inicjatywa;
        this.x = x;
        this.y = y;
        this.wiek = 0;
        this.swiat = swiat;
    }

    public abstract void akcja();
    public abstract void kolizja(Organizm inny);
    public abstract void dodajPotomka(int x, int y);
    public abstract String getGatunek();
    public abstract Color getKolor();

    public int getInicjatywa() { return inicjatywa; }
    public int getWiek() { return wiek; }
    public int getSila() { return sila; }
    public int getX() { return x; }
    public int getY() { return y; }
    public boolean getCzyZyje() { return czyZyje; }
    
    public boolean czyJestMiesozerny() { 
        return false; 
    }
    
    public void setX(int noweX) { x = noweX; }
    public void setY(int noweY) { y = noweY; }
    public void setWiek(int w) { wiek = w; }
    public void setSila(int s) { sila = s; }
    public void setCzyZyje(boolean stan) { czyZyje = stan; }

    public void zwiekszWiek() { wiek++; }
    public void zwiekszSila(int bonus) { sila += bonus; }
}