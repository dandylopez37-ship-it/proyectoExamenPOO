package modelo;

public class Casilla {
    private boolean esMina;
    private boolean descubierta;
    private boolean marcada;
    private int minasAdyacentes;
    private int fila;
    private int columna;

    public Casilla(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
        this.esMina = false;
        this.descubierta = false;
        this.marcada = false;
        this.minasAdyacentes = 0;
    }

    public boolean esMina() {
        return esMina;
    }

    public void setMina(boolean mina) {
        this.esMina = mina;
    }

    public boolean isDescubierta() {
        return descubierta;
    }

    public void setDescubierta(boolean descubierta) {
        this.descubierta = descubierta;
    }

    public boolean isMarcada() {
        return marcada;
    }

    public void setMarcada(boolean marcada) {
        this.marcada = marcada;
    }

    public int getMinasAdyacentes() {
        return minasAdyacentes;
    }

    public void setMinasAdyacentes(int minasAdyacentes) {
        this.minasAdyacentes = minasAdyacentes;
    }

    public int getFila() {
        return fila;
    }

    public int getColumna() {
        return columna;
    }
}
