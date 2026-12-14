package agh.po.symulator;

public class SkrzyniaBiegow extends Komponent {

    int iloscBiegow;
    int aktualnePrzelozenie;
    String model;
    float cena;
    int waga;

    public Sprzeglo sprzeglo;

    public SkrzyniaBiegow(int ileB, String model, float cena, int waga){
        this.iloscBiegow = ileB;
        this.aktualnePrzelozenie = 0;
        this.cena = cena;
        this.waga = waga;
        this.model = model;
        this.sprzeglo = new Sprzeglo();
    }

   public void zwiekszBieg() throws Exception{
        if(!sprzeglo.stanSprzegla){
            throw new Exception("Sprzeglo zwolnione!");
        }
        if (this.aktualnePrzelozenie < this.iloscBiegow) {
            this.aktualnePrzelozenie += 1;
        } else {
            System.out.print("Maksymalny bieg!");
        }
    }

    public void zmniejszBieg() throws Exception{
        if(!sprzeglo.stanSprzegla){
            throw new Exception("Sprzeglo zwolnione!");
        }
        if(this.aktualnePrzelozenie > -1){
            this.aktualnePrzelozenie -= 1;
        } else{
            System.out.print("Nie mozna zmniejszyc!");
        }
    }

    int getAktualnePrzelozenie(){
        return this.aktualnePrzelozenie;
    }

    public boolean getSprzeglo(){
        return this.sprzeglo.stanSprzegla;
    }
}
