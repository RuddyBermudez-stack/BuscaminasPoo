package vista;

import java.util.InputMismatchException;
import java.util.Scanner;
import modelo.Casilla;
import modelo.CasillaMina;
import modelo.Tablero;

/**
 * Vista encargada de mostrar el tablero en consola y leer entradas del usuario.
 */
public class ConsolaVista {

    private final Scanner scanner;

    public ConsolaVista() {
        this.scanner = new Scanner(System.in);
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public String pedirNombreJugador() {
        System.out.print("Ingresa tu nombre: ");
        return scanner.nextLine();
    }

    public int pedirOpcionMenu() {
        System.out.println("\n=== BUSCAMINAS POO ===");
        System.out.println("1. Descubrir casilla (ej. A5)");
        System.out.println("2. Marcar / desmarcar casilla (ej. B3)");
        System.out.println("3. Guardar partida");
        System.out.println("4. Cargar partida");
        System.out.println("5. Nueva partida");
        System.out.println("0. Salir");
        System.out.print("Elige una opcion: ");

        try {
            int opcion = scanner.nextInt();
            scanner.nextLine(); // Limpia salto de linea
            return opcion;
        } catch (InputMismatchException e) {
            scanner.nextLine(); // Limpia entrada invalida
            throw e;
        }
    }

    public String pedirCoordenada() {
        System.out.print("Ingresa coordenada (fila A-J y columna 1-10, ej. A5): ");
        return scanner.nextLine().trim().toUpperCase();
    }

    public void mostrarTablero(Tablero tablero, boolean revelarMinas) {
        System.out.println("\n   1 2 3 4 5 6 7 8 9 10");
        for (int f = 0; f < tablero.getFilas(); f++) {
            char letraFila = (char) ('A' + f);
            System.out.print(letraFila + "  ");
            for (int c = 0; c < tablero.getColumnas(); c++) {
                Casilla casilla = tablero.getCasilla(f, c);
                System.out.print(obtenerSimboloCasilla(casilla, revelarMinas) + " ");
            }
            System.out.println();
        }
    }

    private String obtenerSimboloCasilla(Casilla casilla, boolean revelarMinas) {
        if (revelarMinas && casilla instanceof CasillaMina) {
            return "X";
        }
        if (!casilla.isDescubierta()) {
            return casilla.isMarcada() ? "F" : "#";
        }
        if (casilla instanceof CasillaMina) {
            return "X";
        }
        int adyacentes = casilla.getMinasAdyacentes();
        return adyacentes == 0 ? "V" : String.valueOf(adyacentes);
    }

    public void cerrar() {
        scanner.close();
    }
}
