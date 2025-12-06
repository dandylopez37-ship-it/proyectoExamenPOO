package vista;

import modelo.Casilla;
import modelo.Tablero;
import java.util.Scanner;

public class VistaConsola {
    private Scanner scanner;

    public VistaConsola() {
        this.scanner = new Scanner(System.in);
    }

    public void mostrarTablero(Tablero tablero, boolean mostrarMinas) {
        System.out.println("\n  1 2 3 4 5 6 7 8 9 10");
        
        for (int i = 0; i < tablero.getFilas(); i++) {
            char letra = (char) ('A' + i);
            System.out.print(letra + " ");
            
            for (int j = 0; j < tablero.getColumnas(); j++) {
                Casilla casilla = tablero.getCasilla(i, j);
                System.out.print(obtenerSimbolo(casilla, mostrarMinas) + " ");
            }
            
            System.out.println();
        }
        System.out.println();
    }

    private String obtenerSimbolo(Casilla casilla, boolean mostrarMinas) {
        if (casilla.isDescubierta()) {
            if (casilla.esMina()) {
                return "X";
            } else if (casilla.getMinasAdyacentes() > 0) {
                return String.valueOf(casilla.getMinasAdyacentes());
            } else {
                return "V";
            }
        } else if (casilla.isMarcada()) {
            return "F";
        } else if (mostrarMinas && casilla.esMina()) {
            return "X";
        } else {
            return ".";
        }
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public void mostrarError(String error) {
        System.err.println("ERROR: " + error);
    }

    public void mostrarMenu() {
        System.out.println("=== BUSCAMINAS ===");
        System.out.println("1. Nuevo Juego");
        System.out.println("2. Cargar Juego");
        System.out.println("3. Salir");
        System.out.print("Seleccione una opcion: ");
    }

    public void mostrarMenuJuego() {
        System.out.println("\n--- OPCIONES ---");
        System.out.println("1. Descubrir casilla");
        System.out.println("2. Marcar/Desmarcar casilla");
        System.out.println("3. Guardar juego");
        System.out.println("4. Salir al menu principal");
        System.out.print("Seleccione una opcion: ");
    }

    public int leerOpcion() {
        try {
            return scanner.nextInt();
        } catch (Exception e) {
            scanner.nextLine();
            return -1;
        }
    }

    public String leerCoordenadas() {
        scanner.nextLine();
        System.out.print("Ingrese coordenadas (ej: A5): ");
        return scanner.nextLine().toUpperCase().trim();
    }

    public String leerNombreJugador() {
        scanner.nextLine();
        System.out.print("Ingrese su nombre: ");
        return scanner.nextLine().trim();
    }

    public void mostrarVictoria(int movimientos) {
        System.out.println("\n========================================");
        System.out.println("    ¡FELICIDADES! HAS GANADO");
        System.out.println("    Movimientos realizados: " + movimientos);
        System.out.println("========================================\n");
    }

    public void mostrarDerrota() {
        System.out.println("\n========================================");
        System.out.println("    ¡BOOM! HAS PERDIDO");
        System.out.println("    Encontraste una mina");
        System.out.println("========================================\n");
    }

    public void limpiarPantalla() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }

    public void cerrar() {
        scanner.close();
    }
}
