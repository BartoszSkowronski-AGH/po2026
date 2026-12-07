package agh.po.symulator;

import org.junit.Test;

import static org.junit.Assert.*;

public class SkrzyniaBiegowTest {

    SkrzyniaBiegow skrzyniaT = new SkrzyniaBiegow(6);
    Sprzeglo sprzegloT = new Sprzeglo();

    @Test
    public void zwiekszBieg() {
        skrzyniaT.aktualnePrzelozenie = 5;
        sprzegloT.stanSprzegla = false;
        assertEquals(skrzyniaT.aktualnePrzelozenie, 5);
        skrzyniaT.aktualnePrzelozenie = 6;
        sprzegloT.stanSprzegla = true;
        assertEquals(skrzyniaT.aktualnePrzelozenie, 6);
    }

    @Test
    public void zmniejszBieg() {
        skrzyniaT.aktualnePrzelozenie = 1;
        sprzegloT.stanSprzegla = false;
        assertEquals(skrzyniaT.aktualnePrzelozenie, 1);
        skrzyniaT.aktualnePrzelozenie = 0;
        sprzegloT.stanSprzegla = true;
        assertEquals(skrzyniaT.aktualnePrzelozenie, 0);
    }
}