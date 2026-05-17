public class Lampa extends Urzadzenie implements InterfejsRegulowanie, InterfejsPrzelaczanie {
private int poziomSwiatla; //eksluzywna wlasciwosc lampy
 public Lampa (String id, String nazwa, String lokalizacja ){
     super(id, nazwa, lokalizacja);
     this.poziomSwiatla = 0;  //0, default
 }
 @Override
    public void wlacz(){
     zmienStatus(StatusUrzadzenia.WLACZONE);
     if(poziomSwiatla == 0) poziomSwiatla = 100;
     System.out.println(NazwaUrzadzenia + "wlączono.");
 }

 @Override
    public void wylacz() {
     zmienStatus(StatusUrzadzenia.WYLACZONE);
     poziomSwiatla = 0;
     System.out.println(NazwaUrzadzenia + "wyłączone.");
 }
 @Override
    public void ustawWartosc (double Wartosc){
     this.poziomSwiatla = (int) Wartosc;
     System.out.println(NazwaUrzadzenia + " usawiono jasnośc na: " + poziomSwiatla + ".");

 }
    //Nadpisane pobierzSczegolowyOpis()
    @Override
    public String pobierzSczegolowyOpis() {
        return "Lampa [" + ID + "] '" + NazwaUrzadzenia + "' (" + Lokalizacja +
                ") - Status: " + status + ", Jasność: " + poziomSwiatla + "%";
    }
}
