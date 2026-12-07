package agh.po.symulator;

import org.junit.Test;

import java.io.PrintStream;

import static org.junit.Assert.*;

public class SilnikTest {

    Silnik silnikT = new Silnik(1000);

    @Test
    public void zwiekszObroty() {
        silnikT.zatrzymaj();
        silnikT.zmniejszObroty();
        assertEquals(silnikT.obroty, 0);
    }

    @Test
    public void zmniejszObroty() {
        silnikT.uruchom();
        silnikT.zwiekszObroty();
        assertEquals(silnikT.obroty, 1000);
    }
}