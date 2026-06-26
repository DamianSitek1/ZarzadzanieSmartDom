import javax.swing.*;
import java.awt.*;

public class MainGUI {
    private ZarzadcaSmartDom zarzadca;
    private JFrame frame;
    private JTextArea textArea;

    public MainGUI() {
        zarzadca = new ZarzadcaSmartDom();
        budujOkienko();
    }

    private void budujOkienko() {
        frame = new JFrame("Panel Zarządzania Smart Dom - Zaliczenie B");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 500);
        frame.setLayout(new BorderLayout());

        // Obszar tekstowy do wyświetlania urządzeń
        textArea = new JTextArea();
        textArea.setEditable(false);
        textArea.setFont(new Font("Consolas", Font.PLAIN, 12));
        frame.add(new JScrollPane(textArea), BorderLayout.CENTER);

        // Panel akcji z siatką: 4 wiersze, 2 kolumny
        JPanel panelAkcji = new JPanel();
        panelAkcji.setLayout(new GridLayout(4, 2, 5, 5));

        // Tworzenie przycisków dla wszystkich 4 urządzeń
        JButton btnDodajLampe = new JButton(" Dodaj Lampę");
        JButton btnDodajTermostat = new JButton(" Dodaj Termostat");
        JButton btnDodajTV = new JButton(" Dodaj Telewizor");
        JButton btnDodajCzujnik = new JButton(" Dodaj Czujnik Ruchu");

        // Przyciski systemowe (Wyświetlanie i Pliki)
        JButton btnPokaz = new JButton(" Pokaż stan urządzeń");
        JButton btnZapisz = new JButton(" Zapisz stan do pliku");
        JButton btnWczytaj = new JButton(" Wczytaj stan z pliku");
        JLabel lblInfo = new JLabel(" Status: Gotowy", SwingConstants.CENTER);

        // Dodawanie przycisków do panelu w odpowiedniej kolejności
        panelAkcji.add(btnDodajLampe);
        panelAkcji.add(btnDodajTermostat);
        panelAkcji.add(btnDodajTV);
        panelAkcji.add(btnDodajCzujnik);
        panelAkcji.add(btnPokaz);
        panelAkcji.add(btnZapisz);
        panelAkcji.add(btnWczytaj);
        panelAkcji.add(lblInfo);

        frame.add(panelAkcji, BorderLayout.SOUTH);

        //  DODAJ LAMPĘ
        btnDodajLampe.addActionListener(e -> {
            String id = JOptionPane.showInputDialog(frame, "Podaj ID lampy:");
            String nazwa = JOptionPane.showInputDialog(frame, "Podaj Nazwę lampy:");
            String lokalizacja = JOptionPane.showInputDialog(frame, "Podaj Lokalizację (np. Salon):");

            try {
                Lampa nowaLampa = new Lampa(id, nazwa, lokalizacja);
                zarzadca.dodajUrzadzenie(nowaLampa);
                odswiezTekst("Dodano pomyślnie lampę: " + nazwa);
            } catch (NieprawidloweDaneWyjatek ex) {
                JOptionPane.showMessageDialog(frame, ex.getMessage(), "Błąd walidacji", JOptionPane.ERROR_MESSAGE);
            }
        });

        //  DODAJ TERMOSTAT
        btnDodajTermostat.addActionListener(e -> {
            String id = JOptionPane.showInputDialog(frame, "Podaj ID termostatu:");
            String nazwa = JOptionPane.showInputDialog(frame, "Podaj Nazwę termostatu:");
            String lokalizacja = JOptionPane.showInputDialog(frame, "Podaj Lokalizację (np. Sypialnia):");

            try {
                Termostat nowyTermostat = new Termostat(id, nazwa, lokalizacja);
                zarzadca.dodajUrzadzenie(nowyTermostat);
                odswiezTekst("Dodano pomyślnie termostat: " + nazwa);
            } catch (NieprawidloweDaneWyjatek ex) {
                JOptionPane.showMessageDialog(frame, ex.getMessage(), "Błąd walidacji", JOptionPane.ERROR_MESSAGE);
            }
        });

        //  DODAJ TELEWIZOR
        btnDodajTV.addActionListener(e -> {
            String id = JOptionPane.showInputDialog(frame, "Podaj ID telewizora:");
            String nazwa = JOptionPane.showInputDialog(frame, "Podaj Nazwę telewizora:");
            String lokalizacja = JOptionPane.showInputDialog(frame, "Podaj Lokalizację (np. Salon):");

            try {
                Telewizor nowyTV = new Telewizor(id, nazwa, lokalizacja);
                zarzadca.dodajUrzadzenie(nowyTV);
                odswiezTekst("Dodano pomyślnie telewizor: " + nazwa);
            } catch (NieprawidloweDaneWyjatek ex) {
                JOptionPane.showMessageDialog(frame, ex.getMessage(), "Błąd walidacji", JOptionPane.ERROR_MESSAGE);
            }
        });

        //  DODAJ CZUJNIK RUCHU
        btnDodajCzujnik.addActionListener(e -> {
            String id = JOptionPane.showInputDialog(frame, "Podaj ID czujnika:");
            String nazwa = JOptionPane.showInputDialog(frame, "Podaj Nazwę czujnika:");
            String lokalizacja = JOptionPane.showInputDialog(frame, "Podaj Lokalizację (np. Korytarz):");

            try {
                CzujnikRuchu nowyCzujnik = new CzujnikRuchu(id, nazwa, lokalizacja);
                zarzadca.dodajUrzadzenie(nowyCzujnik);
                odswiezTekst("Dodano pomyślnie czujnik ruchu: " + nazwa);
            } catch (NieprawidloweDaneWyjatek ex) {
                JOptionPane.showMessageDialog(frame, ex.getMessage(), "Błąd walidacji", JOptionPane.ERROR_MESSAGE);
            }
        });

        //  POKAŻ URZĄDZENIA
        btnPokaz.addActionListener(e -> {
            StringBuilder sb = new StringBuilder("=== STAN URZĄDZEŃ SMART DOM ===\n\n");
            if (zarzadca.getListaUrzadzen().isEmpty()) {
                sb.append("Brak urządzeń w systemie. Dodaj nowe urządzenia lub wczytaj z pliku.");
            } else {
                for (Urzadzenie u : zarzadca.getListaUrzadzen()) {
                    sb.append(u.pobierzSzczegolowyOpis()).append("\n");
                }
            }
            textArea.setText(sb.toString());
            lblInfo.setText(" Wyświetlono listę");
        });

        //  ZAPISZ DO PLIKU
        btnZapisz.addActionListener(e -> {
            zarzadca.zapiszStanyDoPliku("smartdom_save.dat");
            lblInfo.setText(" Zapisano do pliku!");
            JOptionPane.showMessageDialog(frame, "Stan systemu został pomyślnie zapisany do pliku smartdom_save.dat", "Zapis zakończony", JOptionPane.INFORMATION_MESSAGE);
        });

        //  WCZYTAJ Z PLIKU
        btnWczytaj.addActionListener(e -> {
            zarzadca.wczytajStanyZPliku("smartdom_save.dat");
            lblInfo.setText(" Wczytano z pliku!");
            btnPokaz.doClick(); // Automatycznie odświeżamy widok po wczytaniu danych
        });

        // Wyśrodkowanie okna na ekranie i pokazanie go
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void odswiezTekst(String komunikat) {
        textArea.setText(komunikat + "\n\n[Kliknij przycisk 'Pokaż stan urządzeń', aby odświeżyć pełną listę]");
    }

    public static void main(String[] args) {
        // Bezpieczne uruchomienie wątku GUI Swinga??
        SwingUtilities.invokeLater(() -> new MainGUI());
    }
}