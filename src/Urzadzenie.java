import java.io.Serializable;

//  Serializable
public abstract class Urzadzenie implements Serializable {
    protected String ID;
    protected String NazwaUrzadzenia;
    protected String Lokalizacja;
    protected StatusUrzadzenia status;

    // Aktualizacja konstruktora o obsługę błędów
    public Urzadzenie(String ID, String NazwaUrzadzenia, String Lokalizacja) throws NieprawidloweDaneWyjatek {
        if (ID == null || ID.trim().isEmpty()) {
            throw new NieprawidloweDaneWyjatek("ID urządzenia nie może być puste!");
        }
        if (NazwaUrzadzenia == null || NazwaUrzadzenia.trim().isEmpty()) {
            throw new NieprawidloweDaneWyjatek("Nazwa urządzenia nie może być pusta!");
        }

        this.ID = ID;
        this.NazwaUrzadzenia = NazwaUrzadzenia;
        this.Lokalizacja = Lokalizacja;
        this.status = StatusUrzadzenia.WYLACZONE;
    }

    public StatusUrzadzenia pobierzStatus() { return this.status; }
    public void zmienStatus(StatusUrzadzenia nowyStatus){ this.status = nowyStatus; }
    public String getID() { return ID; }

    public abstract String pobierzSzczegolowyOpis();
}

