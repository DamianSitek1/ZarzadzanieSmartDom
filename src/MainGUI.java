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
        frame = new JFrame("Panel Zarządzania Smart Dom");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 400);
        frame.setLayout(new BorderLayout());

        textArea = new JTextArea();
        textArea.setEditable(false);
        frame.add(new JScrollPane(textArea), BorderLayout.CENTER);

        JPanel panelAkcji = new JPanel();
        panelAkcji.setLayout(new GridLayout(2, 2, 5, 5));

        JButton btnDodajLampe = new JButton("Dodaj nową Lampę");
        JButton btnPokaz = new JButton("Pokaż urządzenia");
        JButton btnZapisz = new JButton("Zapisz do pliku");
        JButton btnWczytaj = new JButton("Wczytaj z pliku");

        panelAkcji.add(btnDodajLampe);
        panelAkcji.add(btnPokaz);
        panelAkcji.add(btnZapisz);
        panelAkcji.add(btnWczytaj);

        frame.add(panelAkcji, BorderLayout.SOUTH);

        btnDodajLampe.addActionListener(e -> {
            String id = JOptionPane.showInputDialog(frame, "Podaj ID lampy:");
            String nazwa = JOptionPane.showInputDialog(frame, "Podaj Nazwę lampy:");
            String lokalizacja = JOptionPane.showInputDialog(frame, "Podaj Lokalizację (np. Salon):");

            try {
                Lampa nowaLampa = new Lampa(id, nazwa, lokalizacja);
                zarzadca.dodajUrzadzenie(nowaLampa);
                odswiezTekst("Dodano nowe urządzenie: " + nazwa);
            } catch (NieprawidloweDaneWyjatek ex) {
                // Wyświetlenie okienka z błędem - Wymóg 2
                JOptionPane.showMessageDialog(frame, ex.getMessage(), "Błąd walidacji", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Akcja: Pokaż listę
        btnPokaz.addActionListener(e -> {
            StringBuilder sb = new StringBuilder("--- URZĄDZENIA W SYSTEMIE ---\n");
            for (Urzadzenie u : zarzadca.getListaUrzadzen()) {
                sb.append(u.pobierzSzczegolowyOpis()).append("\n");
            }
            textArea.setText(sb.toString());
        });

        //Zapisz do pliku
        btnZapisz.addActionListener(e -> {
            zarzadca.zapiszStanyDoPliku("smartdom_save.dat");
            odswiezTekst("Stan systemu został zapisany.");
        });

        //Wczytaj z pliku
        btnWczytaj.addActionListener(e -> {
            zarzadca.wczytajStanyZPliku("smartdom_save.dat");
            btnPokaz.doClick(); // odświeżamy widok po wczytaniu
        });

        frame.setVisible(true);
    }

    private void odswiezTekst(String komunikat) {
        textArea.setText(komunikat + "\n\nKliknij 'Pokaż urządzenia' aby odświeżyć listę.");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainGUI());
    }
}