package test;

import modelo.Tablero;
import modelo.Casilla;
import excepciones.CasillaYaDescubiertaException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class TableroTest {
    private Tablero tablero;

    @BeforeEach
    public void setUp() {
        tablero = new Tablero();
    }

    @Test
    public void testTableroInicializadoCorrectamente() {
        assertEquals(8, tablero.getFilas());
        assertEquals(10, tablero.getColumnas());
        assertFalse(tablero.isJuegoTerminado());
    }

    @Test
    public void testCasillasInicializadas() {
        for (int i = 0; i < tablero.getFilas(); i++) {
            for (int j = 0; j < tablero.getColumnas(); j++) {
                Casilla casilla = tablero.getCasilla(i, j);
                assertNotNull(casilla);
            }
        }
    }

    @Test
    public void testDescubrirCasillaValida() {
        try {
            tablero.descubrirCasilla(0, 0);
            assertTrue(tablero.getCasilla(0, 0).isDescubierta());
        } catch (CasillaYaDescubiertaException e) {
            fail("No deberia lanzar excepcion");
        }
    }

    @Test
    public void testDescubrirCasillaYaDescubierta() {
        try {
            tablero.descubrirCasilla(0, 0);
            assertThrows(CasillaYaDescubiertaException.class, () -> {
                tablero.descubrirCasilla(0, 0);
            });
        } catch (CasillaYaDescubiertaException e) {
            fail("No deberia lanzar excepcion en primera descubierta");
        }
    }

    @Test
    public void testDescubrirCasillaFueraDeRango() {
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> {
            tablero.descubrirCasilla(-1, 0);
        });
    }

    @Test
    public void testMarcarCasilla() {
        tablero.marcarCasilla(0, 0);
        assertTrue(tablero.getCasilla(0, 0).isMarcada());
    }

    @Test
    public void testDesmarcarCasilla() {
        tablero.marcarCasilla(0, 0);
        tablero.marcarCasilla(0, 0);
        assertFalse(tablero.getCasilla(0, 0).isMarcada());
    }

    @Test
    public void testMarcarCasillaFueraDeRango() {
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> {
            tablero.marcarCasilla(10, 10);
        });
    }
}
