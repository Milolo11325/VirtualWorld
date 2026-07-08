package core;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import rosliny.*;
import zwierzeta.*;

public class OknoGry extends JFrame {
    private Swiat swiat;
    private PanelGry plansza;
    private JTextArea poleTekstoweLogi;

    public OknoGry(int szerokosc, int wysokosc) {
        this.swiat = new Swiat(szerokosc, wysokosc);
        this.swiat.generujPoczatkoweOrganizmy();

        ustawWlasciwosciOkna();
        zbudujPrawyPanel();
        zbudujPlanszeGry();
        skonfigurujSterowanieKlawiatura();

        pack(); // dopasowuje rozmiar okna do jego elementow
        setLocationRelativeTo(null); // ustawia okno na srodek ekranu
        aktualizujWidok();
    }

    private void ustawWlasciwosciOkna() {
        setTitle("Wirtualny Swiat - Milosz Kaufman 208277");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
    }

    private void zbudujPrawyPanel() {
        JPanel prawyPanel = new JPanel(new BorderLayout());
        prawyPanel.setPreferredSize(new Dimension(300, 600));

        // przyciski
        JPanel panelPrzyciskow = new JPanel(new GridLayout(6, 1, 0, 5));
        panelPrzyciskow.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        dodajPrzycisk("Nowa Tura", KeyEvent.VK_SPACE, panelPrzyciskow);
        dodajPrzycisk("Aktywuj Umiejetnosc", KeyEvent.VK_U, panelPrzyciskow);
        dodajPrzycisk("Zapisz Gre", KeyEvent.VK_S, panelPrzyciskow);
        dodajPrzycisk("Wczytaj Gre", KeyEvent.VK_L, panelPrzyciskow);
        dodajPrzycisk("Wyjdź", KeyEvent.VK_Q, panelPrzyciskow);

        JButton przyciskNowaGra = new JButton("Nowa Gra");
        przyciskNowaGra.setFocusable(false);
        przyciskNowaGra.addActionListener(e -> {
            this.dispose();
            Main.uruchomGre();
        });
        panelPrzyciskow.add(przyciskNowaGra);

        // logi
        poleTekstoweLogi = new JTextArea();
        poleTekstoweLogi.setEditable(false);
        poleTekstoweLogi.setFocusable(false);
        JScrollPane logi = new JScrollPane(poleTekstoweLogi);

        // skladanie prawego panelu
        prawyPanel.add(panelPrzyciskow, BorderLayout.NORTH);
        prawyPanel.add(logi, BorderLayout.CENTER);

        // dodanie panelu do okna
        add(prawyPanel, BorderLayout.EAST);
    }

    private void zbudujPlanszeGry() {
        plansza = new PanelGry();
        plansza.setPreferredSize(new Dimension(600, 600));
        
        // dodanie sledzenia myszy
        plansza.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int szer = swiat.getSzerokosc();
                int wys = swiat.getWysokosc();
                int szerokoscKratki = plansza.getWidth() / szer;
                int wysokoscKratki = plansza.getHeight() / wys;

                int gridX = e.getX() / szerokoscKratki;
                int gridY = e.getY() / wysokoscKratki;

                if (gridX >= 0 && gridX < szer && gridY >= 0 && gridY < wys) {
                    if (swiat.getOrganizmNaPolu(gridX, gridY) == null) {
                        pokazMenuOrganizmow(e.getX(), e.getY(), gridX, gridY);
                    }
                }
            }
        });
        
        add(plansza, BorderLayout.CENTER);
    }

    private void skonfigurujSterowanieKlawiatura() {
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                swiat.wykonajTure(e.getKeyCode());
                aktualizujWidok();
                
                if (swiat.getCzyKoniec()) {
                    System.exit(0);
                }
            }
        });
        
        setFocusable(true);
        requestFocusInWindow();
    }

 
    private void aktualizujWidok() {
        plansza.repaint();
        poleTekstoweLogi.setText("------- DZIENNIK ZDARZEN -------\n");
        for (String log : swiat.getLogi()) {
            poleTekstoweLogi.append("- " + log + "\n");
        }
        poleTekstoweLogi.setCaretPosition(0); // przesuwa suwak na sama gore tekstu
    }

    private void dodajPrzycisk(String nazwa, int kodKlawisza, JPanel panel) {
        JButton przycisk = new JButton(nazwa);
        przycisk.setFocusable(false);
        przycisk.addActionListener(e -> {
            swiat.wykonajTure(kodKlawisza);
            aktualizujWidok();

            if(swiat.getCzyKoniec()){
                System.exit(0);
            }
        });
        panel.add(przycisk);
    }

    private void pokazMenuOrganizmow(int mouseX, int mouseY, int x, int y) {
        JPopupMenu menu = new JPopupMenu();
        
        String[] opcje = {
            "Wilk", "Owca", "Lis", "Zolw", "Antylopa", "CyberOwca",
            "Trawa", "Mlecz", "Guarana", "WilczeJagody", "BarszczSosnowskiego"
        };

        for (String nazwaGatunku : opcje) {
            JMenuItem przedmiot = new JMenuItem(nazwaGatunku);
            przedmiot.addActionListener(e -> {
                Organizm nowyOrg = null;
                switch (nazwaGatunku) {
                    case "Wilk": nowyOrg = new Wilk(x, y, swiat); break;
                    case "Owca": nowyOrg = new Owca(x, y, swiat); break;
                    case "Lis": nowyOrg = new Lis(x, y, swiat); break;
                    case "Zolw": nowyOrg = new Zolw(x, y, swiat); break;
                    case "Antylopa": nowyOrg = new Antylopa(x, y, swiat); break;
                    case "CyberOwca": nowyOrg = new CyberOwca(x, y, swiat); break;
                    case "Trawa": nowyOrg = new Trawa(x, y, swiat); break;
                    case "Mlecz": nowyOrg = new Mlecz(x, y, swiat); break;
                    case "Guarana": nowyOrg = new Guarana(x, y, swiat); break;
                    case "WilczeJagody": nowyOrg = new WilczeJagody(x, y, swiat); break;
                    case "BarszczSosnowskiego": nowyOrg = new BarszczSosnowskiego(x, y, swiat); break;
                }

                if (nowyOrg != null) {
                    swiat.dodajOrganizm(nowyOrg);
                    swiat.dodajLog("Gracz stworzyl: " + nazwaGatunku + " na polu (" + x + ", " + y + ")");
                    aktualizujWidok();
                }
                requestFocusInWindow();
            });
            menu.add(przedmiot);
        }
        menu.show(plansza, mouseX, mouseY);
    }

    private class PanelGry extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            int szer = swiat.getSzerokosc();
            int wys = swiat.getWysokosc();
            int szerokoscKratki = getWidth() / szer;
            int wysokoscKratki = getHeight() / wys;

            g.setColor(Color.LIGHT_GRAY);
            for (int i = 0; i <= szer; i++) {
                g.drawLine(i * szerokoscKratki, 0, i * szerokoscKratki, wys * wysokoscKratki);
            }
            for (int i = 0; i <= wys; i++) {
                g.drawLine(0, i * wysokoscKratki, szer * szerokoscKratki, i * wysokoscKratki);
            }

            //ustawianie czcionki
            int rozmiarCzcionki = (int) (wysokoscKratki * 0.5);
            Font czcionka = new Font("Arial", Font.PLAIN, rozmiarCzcionki);
            g.setFont(czcionka);

            for (Organizm org : swiat.getWszystkieOrganizmy()) {
                if (org.getCzyZyje() && org instanceof Roslina) {
                    rysujOrganizm(g, org, szerokoscKratki, wysokoscKratki);
                }
            }
            for (Organizm org : swiat.getWszystkieOrganizmy()) {
                if (org.getCzyZyje() && org instanceof Zwierze) {
                    rysujOrganizm(g, org, szerokoscKratki, wysokoscKratki);
                }
            }
        }

        private void rysujOrganizm(Graphics g, Organizm org, int szerokoscKratki, int wysokoscKratki) {
            g.setColor(org.getKolor());
            g.fillRect(org.getX() * szerokoscKratki + 1, org.getY() * wysokoscKratki + 1, szerokoscKratki - 2, wysokoscKratki - 2);
            
            g.setColor(Color.BLACK);
            String litera;
            
            if (org.getGatunek().equals("Czlowiek")) {
                litera = "@";
            } else if (org.getGatunek().equals("WilczeJagody")) {
                litera = "j";
            } else if (org instanceof Roslina) {
                litera = org.getGatunek().substring(0, 1).toLowerCase();
            } else {
                litera = org.getGatunek().substring(0, 1).toUpperCase();
            }
            
            int textX = (org.getX() * szerokoscKratki) + (szerokoscKratki / 3);
            int textY = (org.getY() * wysokoscKratki) + (wysokoscKratki / 2) + 5;
            
            g.drawString(litera, textX, textY);
        }
    }
}