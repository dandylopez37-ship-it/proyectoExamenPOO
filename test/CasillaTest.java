package test;

import modelo.Casilla;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CasillaTest {

    @Test
    public void testCasillaInicialNoEsMina() {
        Casilla casilla = new Casilla(0, 0);
        assertFalse(casilla.esMina());
    }

    @Test
    public void testCasillaInicialNoDescubierta() {
        Casilla casilla = new Casilla(0, 0);
        assertFalse(casilla.isDescubierta());
    }

    @Test
    public void testCasillaInicialNoMarcada() {
        Casilla casilla = new Casilla(0, 0);
        assertFalse(casilla.isMarcada());
    }

    @Test
    public void testSetMina() {
        Casilla casilla = new Casilla(0, 0);
        casilla.setMina(true);
        assertTrue(casilla.esMina());
    }

    @Test
    public void testSetDescubierta() {
        Casilla casilla = new Casilla(0, 0);
        casilla.setDescubierta(true);
        assertTrue(casilla.isDescubierta());
    }

    @Test
    public void testSetMarcada() {
        Casilla casilla = new Casilla(0, 0);
        casilla.setMarcada(true);
        assertTrue(casilla.isMarcada());
    }

    @Test
    public void testSetMinasAdyacentes() {
        Casilla casilla = new Casilla(0, 0);
        casilla.setMinasAdyacentes(3);
        assertEquals(3, casilla.getMinasAdyacentes());
    }

    @Test
    public void testGetFila() {
        Casilla casilla = new Casilla(5, 7);
        assertEquals(5, casilla.getFila());
    }

    @Test
    public void testGetColumna() {
        Casilla casilla = new Casilla(5, 7);
        assertEquals(7, casilla.getColumna());
    }
}
