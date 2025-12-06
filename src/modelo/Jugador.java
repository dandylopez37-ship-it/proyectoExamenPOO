package modelo;

import java.io.Serializable;

public class Jugador implements Serializable {
    private static final long serialVersionUID = 1L;
    private String nombre;
    private int movimientos;
    private int casillasDescubiertas;

    public Jugador(String nombre) {
        this.nombre = nombre;
        this.movimientos = 0;
        this.casillasDescubiertas = 0;
    }

    public void incrementarMovimientos() {
        movimientos++;
    }

    public void incrementarCasillasDescubiertas() {
        casillasDescubiertas++;
    }

    public String getNombre() {
        return nombre;
    }

    public int getMovimientos() {
        return movimientos;
    }

    public int getCasillasDescubiertas() {
        return casillasDescubiertas;
    }
}
