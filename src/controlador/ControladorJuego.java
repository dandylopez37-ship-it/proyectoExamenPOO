package controlador;

import modelo.Juego;
import modelo.Tablero;
import vista.VistaConsola;
import excepciones.CasillaYaDescubiertaException;
import excepciones.CoordenadasInvalidasException;
import persistencia.GestorArchivos;
import java.util.InputMismatchException;

public class ControladorJuego {
    private VistaConsola vista;
    private Juego juegoActual;
    private GestorArchivos gestorArchivos;

    public ControladorJuego() {
        this.vista = new VistaConsola();
        this.gestorArchivos = new GestorArchivos();
    }

    public void iniciar() {
        boolean continuar = true;

        while (continuar) {
            vista.mostrarMenu();
            int opcion = vista.leerOpcion();

            switch (opcion) {
                case 1:
                    nuevoJuego();
                    break;
                case 2:
                    cargarJuego();
                    break;
                case 3:
                    continuar = false;
                    vista.mostrarMensaje("Gracias por jugar");
                    break;
                default:
                    vista.mostrarError("Opcion no valida");
            }
        }

        vista.cerrar();
    }

    private void nuevoJuego() {
        String nombre = vista.leerNombreJugador();
        
        if (nombre.isEmpty()) {
            nombre = "Jugador";
        }

        juegoActual = new Juego(nombre);
        jugar();
    }

    private void cargarJuego() {
        try {
            juegoActual = gestorArchivos.cargarJuego();
            vista.mostrarMensaje("Juego cargado exitosamente");
            jugar();
        } catch (Exception e) {
            vista.mostrarError("No se pudo cargar el juego: " + e.getMessage());
        }
    }

    private void jugar() {
        Tablero tablero = juegoActual.getTablero();

        while (!tablero.isJuegoTerminado()) {
            vista.mostrarTablero(tablero, false);
            vista.mostrarMenuJuego();

            int opcion = vista.leerOpcion();

            try {
                switch (opcion) {
                    case 1:
                        descubrirCasilla();
                        break;
                    case 2:
                        marcarCasilla();
                        break;
                    case 3:
                        guardarJuego();
                        break;
                    case 4:
                        return;
                    default:
                        vista.mostrarError("Opcion no valida");
                }
            } catch (InputMismatchException e) {
                vista.mostrarError("Entrada invalida");
            } catch (Exception e) {
                vista.mostrarError(e.getMessage());
            }
        }

        vista.mostrarTablero(tablero, true);

        if (tablero.isVictoria()) {
            vista.mostrarVictoria(juegoActual.getJugador().getMovimientos());
        } else {
            vista.mostrarDerrota();
        }
    }

    private void descubrirCasilla() throws CoordenadasInvalidasException, CasillaYaDescubiertaException {
        String coordenadas = vista.leerCoordenadas();
        int[] pos = parsearCoordenadas(coordenadas);

        Tablero tablero = juegoActual.getTablero();
        tablero.descubrirCasilla(pos[0], pos[1]);
        juegoActual.getJugador().incrementarMovimientos();
    }

    private void marcarCasilla() throws CoordenadasInvalidasException {
        String coordenadas = vista.leerCoordenadas();
        int[] pos = parsearCoordenadas(coordenadas);

        Tablero tablero = juegoActual.getTablero();
        tablero.marcarCasilla(pos[0], pos[1]);
        juegoActual.getJugador().incrementarMovimientos();
    }

    private int[] parsearCoordenadas(String coordenadas) throws CoordenadasInvalidasException {
        if (coordenadas.length() < 2) {
            throw new CoordenadasInvalidasException("Coordenadas invalidas");
        }

        char letra = coordenadas.charAt(0);
        String numeroStr = coordenadas.substring(1);

        if (letra < 'A' || letra > 'H') {
            throw new CoordenadasInvalidasException("Fila debe estar entre A y H");
        }

        try {
            int numero = Integer.parseInt(numeroStr);
            if (numero < 1 || numero > 10) {
                throw new CoordenadasInvalidasException("Columna debe estar entre 1 y 10");
            }

            int fila = letra - 'A';
            int columna = numero - 1;

            return new int[]{fila, columna};
        } catch (NumberFormatException e) {
            throw new CoordenadasInvalidasException("Formato de coordenadas invalido");
        }
    }

    private void guardarJuego() {
        try {
            gestorArchivos.guardarJuego(juegoActual);
            vista.mostrarMensaje("Juego guardado exitosamente");
        } catch (Exception e) {
            vista.mostrarError("No se pudo guardar el juego: " + e.getMessage());
        }
    }
}
