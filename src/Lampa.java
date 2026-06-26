import java.io.Serializable; // <- Dodane do obsługi plików z Kroku 1

public class Lampa extends Urzadzenie implements InterfejsRegulowanie, InterfejsPrzelaczanie, Serializable {
    private int poziomSwiatla; // ekskluzywna wlasciwosc lampy


    public Lampa(String id, String nazwa, String lokalizacja) throws NieprawidloweDaneWyjatek {
        super(id, nazwa, lokalizacja); // super teraz sprawdza czy dane nie są puste
        this.poziomSwiatla = 0;  // 0, default
    }

    @Override
    public void wlacz() {
        zmienStatus(StatusUrzadzenia.WLACZONE);
        if(poziomSwiatla == 0) poziomSwiatla = 100;
        System.out.println(NazwaUrzadzenia + " włączono.");
    }

    @Override
    public void wylacz() {
        zmienStatus(StatusUrzadzenia.WYLACZONE);
        poziomSwiatla = 0;
        System.out.println(NazwaUrzadzenia + " wyłączone.");
    }

    @Override
    public void ustawWartosc(double Wartosc) {
        this.poziomSwiatla = (int) Wartosc;
        System.out.println(NazwaUrzadzenia + " ustawiono jasność na: " + poziomSwiatla + ".");
    }

    @Override
    public String pobierzSzczegolowyOpis() { // (Poprawiłem literówkę z Sczegolowy na Szczegolowy)
        return "Lampa [" + ID + "] '" + NazwaUrzadzenia + "' (" + Lokalizacja +
                ") - Status: " + status + ", Jasność: " + poziomSwiatla + "%";
    }
}