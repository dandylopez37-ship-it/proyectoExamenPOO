package modelo;

import excepciones.CasillaYaDescubiertaException;
import java.io.Serializable;
import java.util.Random;

public class Tablero implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final int FILAS = 8;
    private static final int COLUMNAS = 10;
    private static final int NUM_MINAS = 10;
    
    private Casilla[][] casillas;
    private int casillasDescubiertas;
    private boolean juegoTerminado;
    private boolean victoria;

    public Tablero() {
        casillas = new Casilla[FILAS][COLUMNAS];
        inicializarTablero();
        colocarMinas();
        calcularMinasAdyacentes();
        casillasDescubiertas = 0;
        juegoTerminado = false;
        victoria = false;
    }

    private void inicializarTablero() {
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                casillas[i][j] = new Casilla(i, j);
            }
        }
    }

    private void colocarMinas() {
        Random random = new Random();
        int minasColocadas = 0;
        
        while (minasColocadas < NUM_MINAS) {
            int fila = random.nextInt(FILAS);
            int columna = random.nextInt(COLUMNAS);
            
            if (!casillas[fila][columna].esMina()) {
                casillas[fila][columna].setMina(true);
                minasColocadas++;
            }
        }
    }

    private void calcularMinasAdyacentes() {
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                if (!casillas[i][j].esMina()) {
                    casillas[i][j].setMinasAdyacentes(contarMinasAdyacentes(i, j));
                }
            }
        }
    }

    private int contarMinasAdyacentes(int fila, int columna) {
        int contador = 0;
        
        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                int nuevaFila = fila + i;
                int nuevaColumna = columna + j;
                
                if (esValida(nuevaFila, nuevaColumna) && casillas[nuevaFila][nuevaColumna].esMina()) {
                    contador++;
                }
            }
        }
        
        return contador;
    }

    private boolean esValida(int fila, int columna) {
        return fila >= 0 && fila < FILAS && columna >= 0 && columna < COLUMNAS;
    }

    public void descubrirCasilla(int fila, int columna) throws CasillaYaDescubiertaException {
        if (!esValida(fila, columna)) {
            throw new ArrayIndexOutOfBoundsException("Coordenadas fuera del tablero");
        }

        Casilla casilla = casillas[fila][columna];

        if (casilla.isDescubierta()) {
            throw new CasillaYaDescubiertaException("La casilla ya fue descubierta");
        }

        if (casilla.isMarcada()) {
            return;
        }

        casilla.setDescubierta(true);
        casillasDescubiertas++;

        if (casilla.esMina()) {
            juegoTerminado = true;
            victoria = false;
            return;
        }

        if (casilla.getMinasAdyacentes() == 0) {
            revelarCasillasAdyacentes(fila, columna);
        }

        if (casillasDescubiertas == (FILAS * COLUMNAS - NUM_MINAS)) {
            juegoTerminado = true;
            victoria = true;
        }
    }

    private void revelarCasillasAdyacentes(int fila, int columna) {
        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                int nuevaFila = fila + i;
                int nuevaColumna = columna + j;
                
                if (esValida(nuevaFila, nuevaColumna)) {
                    Casilla casillaAdyacente = casillas[nuevaFila][nuevaColumna];
                    
                    if (!casillaAdyacente.isDescubierta() && !casillaAdyacente.isMarcada()) {
                        try {
                            descubrirCasilla(nuevaFila, nuevaColumna);
                        } catch (CasillaYaDescubiertaException e) {
                        }
                    }
                }
            }
        }
    }

    public void marcarCasilla(int fila, int columna) {
        if (!esValida(fila, columna)) {
            throw new ArrayIndexOutOfBoundsException("Coordenadas fuera del tablero");
        }

        Casilla casilla = casillas[fila][columna];
        
        if (!casilla.isDescubierta()) {
            casilla.setMarcada(!casilla.isMarcada());
        }
    }

    public Casilla getCasilla(int fila, int columna) {
        return casillas[fila][columna];
    }

    public boolean isJuegoTerminado() {
        return juegoTerminado;
    }

    public boolean isVictoria() {
        return victoria;
    }

    public int getFilas() {
        return FILAS;
    }

    public int getColumnas() {
        return COLUMNAS;
    }

    public int getCasillasDescubiertas() {
        return casillasDescubiertas;
    }
}
