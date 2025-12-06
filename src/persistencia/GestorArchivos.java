package persistencia;

import modelo.Juego;
import java.io.*;

public class GestorArchivos {
    private static final String ARCHIVO_GUARDADO = "partida_guardada.dat";

    public void guardarJuego(Juego juego) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARCHIVO_GUARDADO))) {
            oos.writeObject(juego);
        }
    }

    public Juego cargarJuego() throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARCHIVO_GUARDADO))) {
            return (Juego) ois.readObject();
        }
    }

    public boolean existePartidaGuardada() {
        File archivo = new File(ARCHIVO_GUARDADO);
        return archivo.exists();
    }
}
