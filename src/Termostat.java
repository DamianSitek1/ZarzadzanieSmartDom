import java.io.Serializable;

public class Termostat extends Urzadzenie implements InterfejsPrzelaczanie, InterfejsRegulowanie, Serializable {

    private double temperaturaDocelowa;


    public Termostat(String id, String nazwa, String lokalizacja) throws NieprawidloweDaneWyjatek {
        super(id, nazwa, lokalizacja);
        this.temperaturaDocelowa = 21.0; // domyślna temperatura
    }

    @Override
    public void wlacz() {
        zmienStatus(StatusUrzadzenia.WLACZONE);
        System.out.println("(Termostat) włączono.");
    }

    @Override
    public void wylacz() {
        zmienStatus(StatusUrzadzenia.WYLACZONE);
        System.out.println("(Termostat) wyłączono.");
    }


    @Override
    public void ustawWartosc(double wartosc) {
        this.temperaturaDocelowa = wartosc;
        System.out.println(NazwaUrzadzenia + " ustawiono docelową temperaturę na: " + temperaturaDocelowa + "°C");
    }

    @Override
    public String pobierzSzczegolowyOpis() {
        return "Termostat [" + ID + "] '" + NazwaUrzadzenia + "' (" + Lokalizacja +
                ") - Status: " + status + ", Docelowa temp: " + temperaturaDocelowa + "°C";
    }
}