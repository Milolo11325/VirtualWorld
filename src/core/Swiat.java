package core;
import java.awt.Point;
import java.awt.event.KeyEvent;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import rosliny.*;
import zwierzeta.*;

public class Swiat {
    private int szerokosc;
    private int wysokosc;
    private List<Organizm> organizmy;
    private boolean czyKoniec;
    private List<String> logi;
    private Random random;

    public Swiat(int szerokosc, int wysokosc) {
        this.szerokosc = szerokosc;
        this.wysokosc = wysokosc;
        this.czyKoniec = false;
        this.organizmy = new ArrayList<>();
        this.logi = new ArrayList<>();
        this.random = new Random();
    }

    public void dodajOrganizm(Organizm organizm) {
        organizmy.add(organizm);
    }

    private void sortujOrganizmy() {
        organizmy.sort((a, b) -> {
            if (a.getInicjatywa() != b.getInicjatywa()) {
                return Integer.compare(b.getInicjatywa(), a.getInicjatywa());
            }
            return Integer.compare(b.getWiek(), a.getWiek());
        });
    }

    public void wykonajTure(int znak) {
        if (czyKoniec) return;

        Czlowiek gracz = null;
        for (Organizm org : organizmy) {
            if (org.getCzyZyje() && org instanceof Czlowiek) {
                gracz = (Czlowiek) org;
                break;
            }
        }

        boolean turaZaakceptowana = false;

        if (znak == KeyEvent.VK_Q) {
            setCzyKoniec(true);
            turaZaakceptowana = true;
        } else if (znak == KeyEvent.VK_S) {
            zapiszSwiat("zapis.json");
        } else if (znak == KeyEvent.VK_L) {
            wczytajSwiat("zapis.json");
        } else if (znak == KeyEvent.VK_U) {
            if (gracz != null) gracz.aktywujUmiejetnosc();
        } else if (znak == KeyEvent.VK_UP) {
            if (gracz != null) gracz.setKierunek(0, -1);
            turaZaakceptowana = true;
        } else if (znak == KeyEvent.VK_DOWN) {
            if (gracz != null) gracz.setKierunek(0, 1);
            turaZaakceptowana = true;
        } else if (znak == KeyEvent.VK_LEFT) {
            if (gracz != null) gracz.setKierunek(-1, 0);
            turaZaakceptowana = true;
        } else if (znak == KeyEvent.VK_RIGHT) {
            if (gracz != null) gracz.setKierunek(1, 0);
            turaZaakceptowana = true;
        } else if (znak == KeyEvent.VK_SPACE) {
            turaZaakceptowana = true;
        }

        if (turaZaakceptowana) {
            czyscLogi();
            sortujOrganizmy();

            for (int i = 0; i < organizmy.size(); ++i) {
                if (organizmy.get(i).getCzyZyje()) {
                    organizmy.get(i).akcja();
                    organizmy.get(i).zwiekszWiek();
                }
            }

            // usunięcie martwych organizmów od końca
            for (int i = organizmy.size() - 1; i >= 0; --i) {
                if (!organizmy.get(i).getCzyZyje()) {
                    organizmy.remove(i);
                }
            }
        }
    }

    public Organizm getOrganizmNaPolu(int x, int y) {
        Organizm znalezionaRoslina = null;

        for (Organizm org : organizmy) {
            if (org.getCzyZyje() && org.getX() == x && org.getY() == y) {
                if (org instanceof Zwierze) {
                    return org;
                }
                znalezionaRoslina = org;
            }
        }
        return znalezionaRoslina;
    }

    public List<Point> getMozliwePola(int x, int y, int skok) {
        List<Point> pola = new ArrayList<>();

        for (int dx = -1; dx <= 1; ++dx) {
            for (int dy = -1; dy <= 1; ++dy) {
                if (dx == 0 && dy == 0) continue;

                int noweX = x + (dx * skok);
                int noweY = y + (dy * skok);

                if (noweX >= 0 && noweX < szerokosc && noweY >= 0 && noweY < wysokosc) {
                    pola.add(new Point(noweX, noweY));
                }
            }
        }
        return pola;
    }

    public List<Point> getWolnePola(int x, int y, int skok) {
        List<Point> wszystkiePola = getMozliwePola(x, y, skok);
        List<Point> wolnePola = new ArrayList<>();

        for (Point pole : wszystkiePola) {
            if (getOrganizmNaPolu(pole.x, pole.y) == null) {
                wolnePola.add(pole);
            }
        }
        return wolnePola;
    }

    public void zapiszSwiat(String nazwaPliku) {
        String json = "{\n";
        json += "  \"szerokosc\": " + this.szerokosc + ",\n";
        json += "  \"wysokosc\": " + this.wysokosc + ",\n";
        json += "  \"organizmy\": [\n";

        int rozmiar = organizmy.size();
        for (int i = 0; i < rozmiar; i++) {
            Organizm org = organizmy.get(i);
            json += "    { ";
            json += "\"gatunek\": \"" + org.getGatunek() + "\", ";
            json += "\"x\": " + org.getX() + ", ";
            json += "\"y\": " + org.getY() + ", ";
            json += "\"sila\": " + org.getSila() + ", ";
            json += "\"wiek\": " + org.getWiek();
            
            if (i < rozmiar - 1) {
                json += " },\n";
            } else {
                json += " }\n";
            }
        }
        
        json += "  ]\n";
        json += "}";

        try {
            Files.writeString(Paths.get(nazwaPliku), json);
        } catch (Exception e) {
            System.err.println("Blad zapisu gry: " + e.getMessage());
        }
    }

    public void wczytajSwiat(String nazwaPliku) {
        try {
            organizmy.clear();

            String zawartosc = Files.readString(Paths.get(nazwaPliku));

            // szukanie wysokosci i szerokosci
            Matcher matcherSzer = Pattern.compile("\"szerokosc\": (\\d+)").matcher(zawartosc);
            Matcher matcherWys = Pattern.compile("\"wysokosc\": (\\d+)").matcher(zawartosc);

            matcherSzer.find();
            matcherWys.find();

            this.szerokosc = Integer.parseInt(matcherSzer.group(1));
            this.wysokosc = Integer.parseInt(matcherWys.group(1));

            // szukanie organizmow
            Pattern wzorOrg = Pattern.compile("\\{ \"gatunek\": \"(\\w+)\", \"x\": (\\d+), \"y\": (\\d+), \"sila\": (\\d+), \"wiek\": (\\d+) \\}");
            Matcher matcherOrg = wzorOrg.matcher(zawartosc);

            while (matcherOrg.find()) {
                String gatunek = matcherOrg.group(1);
                int x = Integer.parseInt(matcherOrg.group(2));
                int y = Integer.parseInt(matcherOrg.group(3));
                int sila = Integer.parseInt(matcherOrg.group(4));
                int wiek = Integer.parseInt(matcherOrg.group(5));

                Organizm nowyOrg = null;

                switch (gatunek) {
                    case "Wilk": nowyOrg = new Wilk(x, y, this); break;
                    case "Owca": nowyOrg = new Owca(x, y, this); break;
                    case "Lis": nowyOrg = new Lis(x, y, this); break;
                    case "Zolw": nowyOrg = new Zolw(x, y, this); break;
                    case "Antylopa": nowyOrg = new Antylopa(x, y, this); break;
                    case "CyberOwca": nowyOrg = new CyberOwca(x, y, this); break;
                    case "Trawa": nowyOrg = new Trawa(x, y, this); break;
                    case "Mlecz": nowyOrg = new Mlecz(x, y, this); break;
                    case "Guarana": nowyOrg = new Guarana(x, y, this); break;
                    case "WilczeJagody": nowyOrg = new WilczeJagody(x, y, this); break;
                    case "BarszczSosnowskiego": nowyOrg = new BarszczSosnowskiego(x, y, this); break;
                    case "Czlowiek": nowyOrg = new Czlowiek(x, y, this); break;
                }

                if (nowyOrg != null) {
                    nowyOrg.setSila(sila);
                    nowyOrg.setWiek(wiek);
                    dodajOrganizm(nowyOrg);
                }
            }
        } catch (Exception e) {
            System.err.println("Blad wczytywania gry: " + e.getMessage());
        }
    }

    private Point getLosoweWolnePoleNaPlanszy() {
        int x, y;
        do {
            x = random.nextInt(szerokosc);
            y = random.nextInt(wysokosc);
        } while (getOrganizmNaPolu(x, y) != null);

        return new Point(x, y);
    }

    public void generujPoczatkoweOrganizmy() {
        int pojemnosc = szerokosc * wysokosc;

        int iloscZwyklychRoslin = (int) ((pojemnosc * 0.10) / 4);
        int iloscRoslinozercow = (int) ((pojemnosc * 0.05) / 3);
        int iloscDrapieznikow = (int) ((pojemnosc * 0.015) / 2);

        if (iloscDrapieznikow < 1) iloscDrapieznikow = 1;
        if (iloscRoslinozercow < 1) iloscRoslinozercow = 1;
        if (iloscZwyklychRoslin < 1) iloscZwyklychRoslin = 1;

        Point cz = getLosoweWolnePoleNaPlanszy();
        dodajOrganizm(new Czlowiek(cz.x, cz.y, this));

        for (int i = 0; i < iloscDrapieznikow; ++i) {
            Point d1 = getLosoweWolnePoleNaPlanszy();
            dodajOrganizm(new Wilk(d1.x, d1.y, this));
            Point d2 = getLosoweWolnePoleNaPlanszy();
            dodajOrganizm(new Lis(d2.x, d2.y, this));
        }

        for (int i = 0; i < iloscRoslinozercow; ++i) {
            Point o = getLosoweWolnePoleNaPlanszy();
            dodajOrganizm(new Owca(o.x, o.y, this));
            Point z = getLosoweWolnePoleNaPlanszy();
            dodajOrganizm(new Zolw(z.x, z.y, this));
            Point a = getLosoweWolnePoleNaPlanszy();
            dodajOrganizm(new Antylopa(a.x, a.y, this));
        }

        Point c = getLosoweWolnePoleNaPlanszy();
        dodajOrganizm(new CyberOwca(c.x, c.y, this));
        Point b1 = getLosoweWolnePoleNaPlanszy();
        dodajOrganizm(new BarszczSosnowskiego(b1.x, b1.y, this));
        Point b2 = getLosoweWolnePoleNaPlanszy();
        dodajOrganizm(new BarszczSosnowskiego(b2.x, b2.y, this));

        for (int i = 0; i < iloscZwyklychRoslin; ++i) {
            Point p = getLosoweWolnePoleNaPlanszy();
            dodajOrganizm(new Trawa(p.x, p.y, this));
            Point p2 = getLosoweWolnePoleNaPlanszy();
            dodajOrganizm(new Mlecz(p2.x, p2.y, this));
            Point p3 = getLosoweWolnePoleNaPlanszy();
            dodajOrganizm(new Guarana(p3.x, p3.y, this));
            Point p4 = getLosoweWolnePoleNaPlanszy();
            dodajOrganizm(new WilczeJagody(p4.x, p4.y, this));
        }
    }

    public void dodajLog(String komunikat) {
        logi.add(komunikat);
    }

    private void czyscLogi() {
        logi.clear();
    }

    public int getSzerokosc() { return szerokosc; }
    public int getWysokosc() { return wysokosc; }
    public boolean getCzyKoniec() { return czyKoniec; }
    public void setCzyKoniec(boolean stan) { czyKoniec = stan; }
    public List<Organizm> getWszystkieOrganizmy() { return organizmy; }
    public List<String> getLogi() { return logi; }
}