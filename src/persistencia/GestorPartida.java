package persistencia;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import modelo.Jugador;
import modelo.Tablero;

/**
 * Gestiona el guardado y carga del estado de una partida mediante
 * serializacion binaria de objetos.
 */
public class GestorPartida {

    public static class EstadoPartida implements Serializable {
        private static final long serialVersionUID = 1L;

        private final Tablero tablero;
        private final Jugador jugador;

        public EstadoPartida(Tablero tablero, Jugador jugador) {
            this.tablero = tablero;
            this.jugador = jugador;
        }

        public Tablero getTablero() {
            return tablero;
        }

        public Jugador getJugador() {
            return jugador;
        }
    }

    public void guardarPartida(String rutaArchivo, Tablero tablero, Jugador jugador) throws IOException {
        try (ObjectOutputStream salida = new ObjectOutputStream(new FileOutputStream(rutaArchivo))) {
            salida.writeObject(new EstadoPartida(tablero, jugador));
        }
    }

    public EstadoPartida cargarPartida(String rutaArchivo) throws IOException, ClassNotFoundException {
        try (ObjectInputStream entrada = new ObjectInputStream(new FileInputStream(rutaArchivo))) {
            return (EstadoPartida) entrada.readObject();
        }
    }
}
