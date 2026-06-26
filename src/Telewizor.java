import java.io.Serializable;

public class Telewizor extends Urzadzenie implements InterfejsPrzelaczanie, InterfejsRegulowanie, Serializable {
    private int glosnosc;
    private int aktualnyKanal;

    public Telewizor(String id, String nazwa, String lokalizacja) throws NieprawidloweDaneWyjatek {
        super(id, nazwa, lokalizacja); // Wywołanie konstruktora bazy sprawdzającego puste pola
        this.glosnosc = 20;            // Domyślna głośność (0-100)
        this.aktualnyKanal = 1;        // Domyślny kanał startowy
    }

    @Override
    public void wlacz() {
        zmienStatus(StatusUrzadzenia.WLACZONE);
        System.out.println("Telewizor '" + NazwaUrzadzenia + "' włączono.");
    }

    @Override
    public void wylacz() {
        zmienStatus(StatusUrzadzenia.WYLACZONE);
        System.out.println("Telewizor '" + NazwaUrzadzenia + "' wyłączono.");
    }

    @Override
    public void ustawWartosc(double wartosc) {
        this.glosnosc = (int) wartosc;
        System.out.println(NazwaUrzadzenia + " - ustawiono głośność na: " + glosnosc + "%");
    }

    public void zmienKanal(int nowyKanal) {
        if (pobierzStatus() == StatusUrzadzenia.WLACZONE) {
            this.aktualnyKanal = nowyKanal;
            System.out.println(NazwaUrzadzenia + " - zmieniono kanał na: " + aktualnyKanal);
        } else {
            System.out.println("Nie można zmienić kanału. Telewizor jest wyłączony!");
        }
    }

    @Override
    public String pobierzSzczegolowyOpis() {
        return "Telewizor [" + ID + "] '" + NazwaUrzadzenia + "' (" + Lokalizacja +
                ") - Status: " + status + ", Kanał: " + aktualnyKanal + ", Głośność: " + glosnosc + "%";
    }
}