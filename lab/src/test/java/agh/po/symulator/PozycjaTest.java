package agh.po.symulator;

import org.junit.Test;

import static org.junit.Assert.*;

public class PozycjaTest {

    @Test
    public void przemiesc() {
        Pozycja pozycjaTest = new Pozycja(10,10);
        Pozycja celTest1 = new Pozycja(10,10);
        pozycjaTest.przemiesc(0.1, 1, celTest1);
        assertEquals(new Pozycja(10,10), pozycjaTest);
    }
}