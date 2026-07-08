package core;
import javax.swing.*;

public class Main {
    public static void main() {
        SwingUtilities.invokeLater(() -> {
            uruchomGre();
        });
    }

    public static void uruchomGre() {
        JTextField poleSzerokosc = new JTextField("20");
        JTextField poleWysokosc = new JTextField("20");
        
        Object[] wiadomosc = {
            "Autor:\nMiłosz Kaufman 208277\n\nPodaj wymiary mapy:",
            "Szerokość:",
            poleSzerokosc,
            "Wysokość:",
            poleWysokosc
        };

        while (true) {
            int opcja = JOptionPane.showConfirmDialog(null, wiadomosc, "WIRTUALNY ŚWIAT", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
            
            if (opcja == JOptionPane.OK_OPTION) {
                try {
                    int szer = Integer.parseInt(poleSzerokosc.getText());
                    int wys = Integer.parseInt(poleWysokosc.getText());
                    
                    if (szer < 5) szer = 5;
                    if (wys < 5) wys = 5;

                    OknoGry okno = new OknoGry(szer, wys);
                    okno.setVisible(true);
                    break;
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, "Podano nieprawidłowe dane.");
                }
            } else {
                System.exit(0);
            }
        }
    }
}