package controlador;

import java.io.IOException;
import java.util.InputMismatchException;
import excepciones.CasillaYaDescubiertaException;
import modelo.Jugador;
import modelo.Tablero;
import persistencia.GestorPartida;
import vista.ConsolaVista;

/**
 * Controlador principal que coordina la logica del juego, la vista en consola
 * y la persistencia de partidas siguiendo el patron MVC.
 */
public class JuegoControlador {

    private static final String ARCHIVO_GUARDADO = "partida_buscaminas.dat";

    private final ConsolaVista vista;
    private final GestorPartida gestorPartida;
    private Tablero tablero;
    private Jugador jugador;
    private boolean juegoTerminado;

    public JuegoControlador() {
        this.vista = new ConsolaVista();
        this.gestorPartida = new GestorPartida();
        this.tablero = new Tablero();
        this.jugador = new Jugador("Jugador");
        this.juegoTerminado = false;
    }

    public void iniciar() {
        String nombre = vista.pedirNombreJugador();
        this.jugador = new Jugador(nombre);
        nuevaPartida();

        boolean ejecutando = true;
        while (ejecutando) {
            vista.mostrarTablero(tablero, juegoTerminado);
            try {
                int opcion = vista.pedirOpcionMenu();
                switch (opcion) {
                    case 1:
                        procesarDescubrir();
                        break;
                    case 2:
                        procesarMarcar();
                        break;
                    case 3:
                        guardarPartida();
                        break;
                    case 4:
                        cargarPartida();
                        break;
                    case 5:
                        nuevaPartida();
                        break;
                    case 0:
                        ejecutando = false;
                        vista.mostrarMensaje("Hasta luego, " + jugador.getNombre() + ".");
                        break;
                    default:
                        vista.mostrarMensaje("Opcion no valida. Elige entre 0 y 5.");
                        break;
                }
            } catch (InputMismatchException e) {
                vista.mostrarMensaje("Error: debes ingresar un numero entero valido.");
            } catch (ArrayIndexOutOfBoundsException e) {
                vista.mostrarMensaje("Error de coordenada: " + e.getMessage());
            } catch (CasillaYaDescubiertaException e) {
                vista.mostrarMensaje("Aviso: " + e.getMessage());
            }
        }
        vista.cerrar();
    }

    private void nuevaPartida() {
        this.tablero = new Tablero();
        this.juegoTerminado = false;
        vista.mostrarMensaje("Nueva partida iniciada para " + jugador.getNombre() + ". ¡Buena suerte!");
    }

    private void procesarDescubrir() throws CasillaYaDescubiertaException {
        if (juegoTerminado) {
            vista.mostrarMensaje("La partida ya termino. Inicia una nueva partida (opcion 5).");
            return;
        }
        int[] coords = parsearCoordenada(vista.pedirCoordenada());
        boolean pisoMina = tablero.descubrirCasilla(coords[0], coords[1]);

        if (pisoMina) {
            juegoTerminado = true;
            vista.mostrarTablero(tablero, true);
            vista.mostrarMensaje("¡BOOM! Pisaste una mina. Has perdido, " + jugador.getNombre() + ".");
        } else if (tablero.esVictoria()) {
            juegoTerminado = true;
            vista.mostrarTablero(tablero, true);
            vista.mostrarMensaje("¡Felicidades, " + jugador.getNombre() + "! Descubriste todas las casillas seguras.");
        }
    }

    private void procesarMarcar() {
        if (juegoTerminado) {
            vista.mostrarMensaje("La partida ya termino. Inicia una nueva partida (opcion 5).");
            return;
        }
        int[] coords = parsearCoordenada(vista.pedirCoordenada());
        tablero.marcarCasilla(coords[0], coords[1]);
        vista.mostrarMensaje("Estado de marca actualizado.");
    }

    private void guardarPartida() {
        try {
            gestorPartida.guardarPartida(ARCHIVO_GUARDADO, tablero, jugador);
            vista.mostrarMensaje("Partida guardada correctamente en " + ARCHIVO_GUARDADO);
        } catch (IOException e) {
            vista.mostrarMensaje("Error al guardar la partida: " + e.getMessage());
        }
    }

    private void cargarPartida() {
        try {
            GestorPartida.EstadoPartida estado = gestorPartida.cargarPartida(ARCHIVO_GUARDADO);
            this.tablero = estado.getTablero();
            this.jugador = estado.getJugador();
            this.juegoTerminado = tablero.esVictoria();
            vista.mostrarMensaje("Partida cargada para " + jugador.getNombre() + ".");
        } catch (IOException | ClassNotFoundException e) {
            vista.mostrarMensaje("No se pudo cargar la partida: " + e.getMessage());
        }
    }

    /**
     * Convierte una coordenada como "A5" o "J10" en indices [fila, columna] (0..9).
     */
    public int[] parsearCoordenada(String entrada) {
        if (entrada == null || entrada.length() < 2 || entrada.length() > 3) {
            throw new ArrayIndexOutOfBoundsException("Usa formato letra de fila (A-J) y numero (1-10), ej. A5.");
        }

        char letraFila = entrada.charAt(0);
        int fila = letraFila - 'A';
        if (fila < 0 || fila >= Tablero.FILAS) {
            throw new ArrayIndexOutOfBoundsException("La fila debe estar entre A y J.");
        }

        int columna;
        try {
            columna = Integer.parseInt(entrada.substring(1)) - 1;
        } catch (NumberFormatException e) {
            throw new InputMismatchException("La columna debe ser un numero entre 1 y 10.");
        }

        if (columna < 0 || columna >= Tablero.COLUMNAS) {
            throw new ArrayIndexOutOfBoundsException("La columna debe estar entre 1 y 10.");
        }

        return new int[]{fila, columna};
    }

    public static void main(String[] args) {
        new JuegoControlador().iniciar();
    }
}

