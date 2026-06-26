import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ZarzadcaSmartDom {
    private List<Urzadzenie> listaUrzadzen;

    public ZarzadcaSmartDom() {
        this.listaUrzadzen = new ArrayList<>();
    }

    public void dodajUrzadzenie(Urzadzenie u) {
        listaUrzadzen.add(u);
    }

    public List<Urzadzenie> getListaUrzadzen() {
        return listaUrzadzen;
    }

    // Operacja zapisu (Wymóg nr 1 i 2)
    public void zapiszStanyDoPliku(String nazwaPliku) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nazwaPliku))) {
            oos.writeObject(listaUrzadzen);
            System.out.println("Zapisano stan systemu do pliku: " + nazwaPliku);
        } catch (IOException e) {
            System.err.println("Błąd podczas zapisu do pliku: " + e.getMessage());
        }
    }

    // Operacja odczytu (Wymóg nr 1 i 2)
    @SuppressWarnings("unchecked")
    public void wczytajStanyZPliku(String nazwaPliku) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(nazwaPliku))) {
            listaUrzadzen = (List<Urzadzenie>) ois.readObject();
            System.out.println("Wczytano stan systemu z pliku: " + nazwaPliku);
        } catch (FileNotFoundException e) {
            System.err.println("Nie znaleziono pliku zapisu: " + nazwaPliku);
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Błąd podczas odczytu pliku: " + e.getMessage());
        }
    }
}