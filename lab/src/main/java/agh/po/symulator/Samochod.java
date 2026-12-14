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

}
