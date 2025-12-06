package test;

import modelo.Jugador;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class JugadorTest {
    private Jugador jugador;

    @BeforeEach
    public void setUp() {
        jugador = new Jugador("Test");
    }

    @Test
    public void testNombreJugador() {
        assertEquals("Test", jugador.getNombre());
    }

    @Test
    public void testMovimientosIniciales() {
        assertEquals(0, jugador.getMovimientos());
    }

    @Test
    public void testIncrementarMovimientos() {
        jugador.incrementarMovimientos();
        assertEquals(1, jugador.getMovimientos());
    }

    @Test
    public void testIncrementarMovimientosMultiple() {
        jugador.incrementarMovimientos();
        jugador.incrementarMovimientos();
        jugador.incrementarMovimientos();
        assertEquals(3, jugador.getMovimientos());
    }

    @Test
    public void testCasillasDescubiertasIniciales() {
        assertEquals(0, jugador.getCasillasDescubiertas());
    }

    @Test
    public void testIncrementarCasillasDescubiertas() {
        jugador.incrementarCasillasDescubiertas();
        assertEquals(1, jugador.getCasillasDescubiertas());
    }
}
