package agh.po.symulator;

public class Silnik extends Komponent{

    int maxObroty;
    int obroty;
    String model;
    float cena;
    int waga;

    public Silnik(int max, String model, float cena, int waga ){
        this.maxObroty = max;
        this.model = model;
        this.waga = waga;
        this.cena = cena;
    }

    public void zatrzymaj(){
        this.obroty = 0;
    }

    public void uruchom(){
        this.obroty = 1000;
    }

    public void zwiekszObroty(){
        if(this.obroty + 500 < this.maxObroty){
            this.obroty+=500;
        } else if (this.obroty < this.maxObroty) {
            this.obroty = this.maxObroty;
        } else{
            System.out.println("Maksymalne obroty!");
        }
    }

    public void zmniejszObroty(){
        if(this.obroty - 500 > 0){
            this.obroty -= 500;
        } else if(this.obroty <= 500){
            this.obroty = 0;
            System.out.println("Silnik zgasł!");
        } else{
            System.out.println("Silnik jest zgaszony!");
        }
    }

    public int getObroty() {
        return this.obroty;
    }

    public int getMaxObroty() {
        return this.maxObroty;
    }

    public String getModel() {
        return this.model;
    }

    public float getCena() {
        return this.cena;
    }

    public int getWaga() {
        return this.waga;
    }

}
