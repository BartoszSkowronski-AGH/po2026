package agh.po.symulator;

public class Pozycja {
    private double x;
    private double y;

    public Pozycja(double X, double Y) {
        this.x = 0;
        this.y = 0;
        this.x = X;
        this.y = Y;
    }

    void aktualizujPozycje(double deltaX, double deltaY) {
        this.x = deltaX;
        this.y = deltaY;
    }

    public double getX() {
        return this.x;
    }

    public double getY() {
        return this.y;
    }

    String getPozycja() {
        return "Obecna pozycja x: " + String.valueOf(this.getX()) + ", y: " + String.valueOf(this.getY());
    }

    void przemiesc(double dt, double V, Pozycja cel) {
        double przesuniecieX = cel.getX() - this.getX();
        double przesuniecieY = cel.getY() - this.getY();
        double odleglosc = Math.sqrt(przesuniecieX * przesuniecieX + przesuniecieY * przesuniecieY);
        if (odleglosc != 0) {
            double dX = V * dt * przesuniecieX / odleglosc;
            double dY = V * dt * przesuniecieY / odleglosc;
            this.aktualizujPozycje(dX, dY);
        } else {
            System.out.print("Jestes u celu!");
        }
    }
}
