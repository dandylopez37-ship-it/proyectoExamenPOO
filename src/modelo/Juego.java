package modelo;

import java.io.Serializable;

public class Juego implements Serializable {
    private static final long serialVersionUID = 1L;
    private Tablero tablero;
    private Jugador jugador;

    public Juego(String nombreJugador) {
        this.tablero = new Tablero();
        this.jugador = new Jugador(nombreJugador);
    }

    public Tablero getTablero() {
        return tablero;
    }

    public Jugador getJugador() {
        return jugador;
    }
}
