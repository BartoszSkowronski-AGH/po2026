package agh.po.symulator;

public class Samochod {

    Silnik silnik;
    SkrzyniaBiegow skrzynia;
    String model;
    int waga;
    String rejestracja;


    public Samochod(String model, int waga, String rejestracja, Silnik silnik, SkrzyniaBiegow skrzynia){
        this.model = model;
        this.skrzynia = skrzynia;
        this.silnik = silnik;
        this.rejestracja = rejestracja;
        this.waga = waga;
    }

    public void uruchom(){
        this.silnik.uruchom();
    }

    public void zatrzymaj(){
        this.silnik.zatrzymaj();
        this.skrzynia.aktualnePrzelozenie = 0;
    }

    public void wcisnijSprzeglo() {
        this.skrzynia.wcisnijSprzeglo();
    }

    public void zwolnijSprzeglo() {
        this.skrzynia.zwolnijSprzeglo();
    }

    public boolean czySprzegloWcisniete() {
        return this.skrzynia.getSprzeglo();
    }

    public String getModel() {
        return this.model;
    }

    public int getWaga() {
        return this.waga;
    }

    public String getRejestracja() {
        return this.rejestracja;
    }

    public Silnik getSilnik() {
        return this.silnik;
    }

    public SkrzyniaBiegow getSkrzynia() {
        return this.skrzynia;
    }


}
