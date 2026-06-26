import java.io.Serializable;

public class CzujnikRuchu extends Urzadzenie implements Serializable {
    private boolean czyWykrytoRuch;

    public CzujnikRuchu(String id, String nazwa, String lokalizacja) throws NieprawidloweDaneWyjatek {
        super(id, nazwa, lokalizacja);
        this.czyWykrytoRuch = false;
        zmienStatus(StatusUrzadzenia.WLACZONE); // Zawsze aktywny domyślnie
    }

    public void wykryjRuch(boolean stan) {
        this.czyWykrytoRuch = stan;
    }

    @Override
    public String pobierzSzczegolowyOpis() {
        return "Czujnik Ruchu [" + ID + "] '" + NazwaUrzadzenia + "' (" + Lokalizacja +
                ") - Status: " + status + ", Wykryto ruch: " + (czyWykrytoRuch ? "TAK" : "NIE");
    }
}