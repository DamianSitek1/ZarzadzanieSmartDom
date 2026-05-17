public abstract class Urzadzenie {
    protected String ID;
    protected String NazwaUrzadzenia;
    protected String Lokalizacja;
    protected StatusUrzadzenia status;

    //konstruktor
    public Urzadzenie(String ID, String NazwaUrzadzenia, String Lokalizacja) {
        this.ID = ID;
        this.NazwaUrzadzenia = NazwaUrzadzenia;
        this.Lokalizacja = Lokalizacja;
        this.status = StatusUrzadzenia.WYLACZONE;
    }

    //pobieranie danych urzadzenia
    public StatusUrzadzenia pobierzStatus() {
        return this.status;
    }

    public void zmienStatus(StatusUrzadzenia nowyStatus){
        this.status = nowyStatus;
    }

    public String getID() {
        return ID;
    }

    public abstract String pobierzSzczegolowyOpis();
}






